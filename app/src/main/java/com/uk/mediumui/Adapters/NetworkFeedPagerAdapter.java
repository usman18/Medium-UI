package com.uk.mediumui.Adapters;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;

import java.util.ArrayList;

public class NetworkFeedPagerAdapter extends FragmentStatePagerAdapter {
	
	private ArrayList<Fragment> fragments;
	
	public NetworkFeedPagerAdapter(FragmentManager fm, ArrayList<Fragment> fragments) {
		super(fm);
		this.fragments = fragments;
	}
	
	@Override
	public Fragment getItem(int i) {
		if (fragments != null) {
			return fragments.get(i);
		}
		return null;
	}
	
	@Override
	public int getCount() {
		if (fragments != null) {
			return fragments.size();
		}
		return 0;
	}
}
