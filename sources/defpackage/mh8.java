package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class mh8 extends e {
    public static final ii3 E = new ii3((byte) 2);
    public final eh8 a;
    public final eh8 b;
    public t7 c;
    public xw3 d;
    public boolean e;
    public final Paint f;
    public ScrollSlidingTextTabStrip h;
    public final lh8[] n;
    public AnimatorSet r;
    public boolean s;
    public boolean w;
    public boolean x;
    public int y;

    public mh8(HashMap hashMap, ArrayList arrayList, int i, boolean z, kw1 kw1Var) {
        super(null);
        this.e = true;
        this.f = new Paint();
        this.n = new lh8[2];
        this.a = new eh8(0, null, hashMap, arrayList, i, z, kw1Var, false);
        this.b = new eh8(1, null, hashMap, arrayList, i, z, kw1Var, false);
    }

    public static a c0(mh8 mh8Var) {
        return mh8Var.actionBar;
    }

    public static a d0(mh8 mh8Var) {
        return mh8Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        eh8 eh8Var = this.a;
        if (eh8Var != null) {
            eh8Var.addThemeColorKeys(hashSet);
        }
        eh8 eh8Var2 = this.b;
        if (eh8Var2 != null) {
            eh8Var2.addThemeColorKeys(hashSet);
        }
    }

    @Override
    public final View createView(Context context) {
        lh8[] lh8VarArr;
        View view;
        lxb.h(nwb.h5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = nwb.j5;
        lxb.l(aVar, 5, i, null);
        boolean z = true;
        lxb.l(this.actionBar, 1, i, null);
        lxb.l(this.actionBar, 3, nwb.I5, null);
        this.actionBar.setBackButtonImage(2131231246);
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null && ((ActionBarLayout) jq5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f = 44.0f;
        this.actionBar.setExtraHeight(bm.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new rx5(this, (byte) 21));
        this.hasOwnBackground = true;
        t7 a = this.actionBar.x().a(0, 2131232512);
        a.N();
        a.I = new z20(this, (byte) 19);
        this.c = a;
        a.setSearchFieldHint(kh6.M0(2131745425, null));
        EditTextBoldCursor searchField = this.c.getSearchField();
        lxb.X(searchField, i, null);
        lxb.v(searchField, i, null);
        lxb.D(searchField, nwb.Me, null);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.h = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.h;
        int i2 = nwb.Y9;
        int i3 = nwb.Z9;
        scrollSlidingTextTabStrip2.M = i2;
        scrollSlidingTextTabStrip2.N = i3;
        scrollSlidingTextTabStrip2.updateColors();
        this.actionBar.addView(this.h, k1f.e(-1, 44, 83));
        this.h.setDelegate(new tm4(this, (byte) 22));
        this.y = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        kh8 kh8Var = new kh8(this, context);
        this.fragmentView = kh8Var;
        kh8Var.setWillNotDraw(false);
        eh8 eh8Var = this.a;
        eh8Var.setParentFragment(this);
        xw3 xw3Var = eh8Var.e0;
        this.d = xw3Var;
        xw3Var.setSizeNotifierLayout(kh8Var);
        for (int i4 = 0; i4 < 4; i4++) {
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        view = eh8Var.d0;
                    } else {
                        view = eh8Var.c0;
                    }
                } else {
                    view = eh8Var.b0;
                }
            } else {
                view = eh8Var.a0;
            }
            ((ViewGroup) view.getParent()).removeView(view);
        }
        FrameLayout frameLayout = eh8Var.a0;
        i46 i46Var = eh8Var.b0;
        wb wbVar = eh8Var.c0;
        View view2 = eh8Var.d0;
        xw3 xw3Var2 = eh8Var.e0;
        eh8 eh8Var2 = this.b;
        eh8Var2.a0 = frameLayout;
        eh8Var2.b0 = i46Var;
        eh8Var2.e0 = xw3Var2;
        eh8Var2.c0 = wbVar;
        eh8Var2.d0 = view2;
        eh8Var2.r0 = false;
        eh8Var2.setParentFragment(this);
        int i5 = 0;
        while (true) {
            lh8VarArr = this.n;
            if (i5 >= lh8VarArr.length) {
                break;
            }
            lh8 lh8Var = new lh8(this, context);
            lh8VarArr[i5] = lh8Var;
            float f2 = f;
            kh8Var.addView(lh8Var, k1f.c(-1.0f, -1));
            if (i5 == 0) {
                lh8 lh8Var2 = lh8VarArr[i5];
                lh8Var2.a = eh8Var;
                lh8Var2.d = eh8Var.L;
            } else if (i5 == 1) {
                lh8 lh8Var3 = lh8VarArr[i5];
                lh8Var3.a = eh8Var2;
                lh8Var3.d = eh8Var2.L;
                lh8Var3.setVisibility(8);
            }
            lh8VarArr[i5].d.setScrollingTouchSlop(1);
            lh8 lh8Var4 = lh8VarArr[i5];
            lh8Var4.b = (FrameLayout) lh8Var4.a.getFragmentView();
            lh8VarArr[i5].d.setClipToPadding(false);
            lh8 lh8Var5 = lh8VarArr[i5];
            lh8Var5.c = lh8Var5.a.getActionBar();
            lh8 lh8Var6 = lh8VarArr[i5];
            lh8Var6.addView(lh8Var6.b, k1f.c(-1.0f, -1));
            lh8 lh8Var7 = lh8VarArr[i5];
            lh8Var7.addView(lh8Var7.c, k1f.c(-2.0f, -1));
            lh8VarArr[i5].c.setVisibility(8);
            lh8VarArr[i5].d.setOnScrollListener(new ok1(this, lh8VarArr[i5].d.getOnScrollListener(), (byte) 6));
            i5++;
            f = f2;
        }
        float f3 = f;
        kh8Var.addView(this.actionBar, k1f.c(-2.0f, -1));
        kh8Var.addView(eh8Var.a0, k1f.e(-1, 48, 83));
        kh8Var.addView(eh8Var.b0, k1f.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        kh8Var.addView(eh8Var.c0, k1f.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip3 = this.h;
        if (scrollSlidingTextTabStrip3 != null) {
            scrollSlidingTextTabStrip3.a(0, kh6.M0(2131749008, null), null);
            this.h.a(1, kh6.M0(2131750422, null), null);
            this.h.setVisibility(0);
            this.actionBar.setExtraHeight(bm.M(f3));
            int currentTabId = this.h.getCurrentTabId();
            if (currentTabId >= 0) {
                lh8VarArr[0].e = currentTabId;
            }
            this.h.c();
        }
        o0(false);
        if (this.h.getCurrentTabId() != this.h.getFirstTabId()) {
            z = false;
        }
        this.e = z;
        if (bm.B(nwb.x0(null, nwb.h5, false)) >= 0.721f) {
            View view3 = this.fragmentView;
            view3.setSystemUiVisibility(view3.getSystemUiVisibility() | 8192);
        }
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nxb(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.h5));
        arrayList.add(new nxb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Me));
        arrayList.add(new nxb(this.c.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.j5));
        int i = nwb.Y9;
        arrayList.add(new nxb(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Z9));
        arrayList.add(new nxb(this.h.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.I5));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.h.getSelectorDrawable()}, (mxb) null, i));
        arrayList.addAll(this.a.getThemeDescriptions());
        arrayList.addAll(this.b.getThemeDescriptions());
        return arrayList;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return this.e;
    }

    public final void m0(String str) {
        this.c.getSearchField().setText(str);
        this.c.getSearchField().setSelection(str.length());
        this.actionBar.H();
    }

    public final void n0(float f) {
        this.actionBar.setTranslationY(f);
        int i = 0;
        while (true) {
            lh8[] lh8VarArr = this.n;
            if (i < lh8VarArr.length) {
                lh8VarArr[i].d.setPinnedSectionOffsetY((int) f);
                i++;
            } else {
                this.fragmentView.invalidate();
                return;
            }
        }
    }

    public final void o0(boolean z) {
        lh8[] lh8VarArr;
        int i = 0;
        while (true) {
            lh8VarArr = this.n;
            if (i >= lh8VarArr.length) {
                break;
            }
            lh8VarArr[i].d.G0();
            i++;
        }
        lh8VarArr[z ? 1 : 0].d.getAdapter();
        lh8VarArr[z ? 1 : 0].d.setPinnedHeaderShadowDrawable(null);
        if (this.actionBar.getTranslationY() != 0.0f) {
            ((ra6) lh8VarArr[z ? 1 : 0].d.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        eh8 eh8Var = this.a;
        if (eh8Var != null) {
            eh8Var.onConfigurationChanged(configuration);
        }
        eh8 eh8Var2 = this.b;
        if (eh8Var2 != null) {
            eh8Var2.onConfigurationChanged(configuration);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        eh8 eh8Var = this.a;
        if (eh8Var != null) {
            eh8Var.onFragmentDestroy();
        }
        eh8 eh8Var2 = this.b;
        if (eh8Var2 != null) {
            eh8Var2.onFragmentDestroy();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        eh8 eh8Var = this.a;
        if (eh8Var != null) {
            eh8Var.onPause();
        }
        eh8 eh8Var2 = this.b;
        if (eh8Var2 != null) {
            eh8Var2.onPause();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        t7 t7Var = this.c;
        if (t7Var != null) {
            t7Var.G(true);
            getParentActivity().getWindow().setSoftInputMode(32);
        }
        eh8 eh8Var = this.a;
        if (eh8Var != null) {
            eh8Var.onResume();
        }
        eh8 eh8Var2 = this.b;
        if (eh8Var2 != null) {
            eh8Var2.onResume();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        int i;
        try {
            super.onThemeColorsChanged();
            t7 t7Var = this.c;
            boolean z = false;
            if (t7Var != null && t7Var.getSearchField() != null) {
                this.c.getSearchField().setCursorColor(nwb.x0(null, nwb.j5, false));
            }
            if (this.fragmentView != null) {
                if (bm.B(nwb.x0(null, nwb.h5, false)) >= 0.721f) {
                    z = true;
                }
                int systemUiVisibility = this.fragmentView.getSystemUiVisibility();
                if (z) {
                    i = systemUiVisibility | 8192;
                } else {
                    i = systemUiVisibility & (-8193);
                }
                if (i != systemUiVisibility) {
                    this.fragmentView.setSystemUiVisibility(i);
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
        try {
            eh8 eh8Var = this.a;
            if (eh8Var != null && eh8Var.fragmentView != null) {
                eh8Var.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            mf4.g(e2, true);
        }
        try {
            eh8 eh8Var2 = this.b;
            if (eh8Var2 != null && eh8Var2.fragmentView != null) {
                eh8Var2.onThemeColorsChanged();
            }
        } catch (Exception e3) {
            mf4.g(e3, true);
        }
    }
}
