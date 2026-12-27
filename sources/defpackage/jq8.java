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
public final class jq8 extends e {
    public static final fm3 H = new fm3((byte) 2);
    public final bq8 a;
    public final bq8 b;
    public t7 c;
    public b14 d;
    public boolean e;
    public final Paint f;
    public ScrollSlidingTextTabStrip h;
    public final iq8[] n;
    public AnimatorSet r;
    public boolean s;
    public boolean w;
    public boolean x;
    public int y;

    public jq8(HashMap hashMap, ArrayList arrayList, int i, boolean z, rx1 rx1Var) {
        super(null);
        this.e = true;
        this.f = new Paint();
        this.n = new iq8[2];
        this.a = new bq8(0, null, hashMap, arrayList, i, z, rx1Var, false);
        this.b = new bq8(1, null, hashMap, arrayList, i, z, rx1Var, false);
    }

    public static a k0(jq8 jq8Var) {
        return jq8Var.actionBar;
    }

    public static a l0(jq8 jq8Var) {
        return jq8Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        bq8 bq8Var = this.a;
        if (bq8Var != null) {
            bq8Var.addThemeColorKeys(hashSet);
        }
        bq8 bq8Var2 = this.b;
        if (bq8Var2 != null) {
            bq8Var2.addThemeColorKeys(hashSet);
        }
    }

    @Override
    public final View createView(Context context) {
        iq8[] iq8VarArr;
        View view;
        qsd.h(ord.b5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = ord.d5;
        qsd.l(aVar, 5, i, null);
        boolean z = true;
        qsd.l(this.actionBar, 1, i, null);
        qsd.l(this.actionBar, 3, ord.C5, null);
        this.actionBar.setBackButtonImage(2131231249);
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null && ((ActionBarLayout) yw5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f = 44.0f;
        this.actionBar.setExtraHeight(an.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new t46(this, (byte) 22));
        this.hasOwnBackground = true;
        t7 a = this.actionBar.y().a(0, 2131232517);
        a.N();
        a.L = new h40(this, (byte) 19);
        this.c = a;
        a.setSearchFieldHint(qo6.M0(2131745323, null));
        EditTextBoldCursor searchField = this.c.getSearchField();
        qsd.X(searchField, i, null);
        qsd.v(searchField, i, null);
        qsd.D(searchField, ord.Ge, null);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.h = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.h;
        int i2 = ord.S9;
        int i3 = ord.T9;
        scrollSlidingTextTabStrip2.P = i2;
        scrollSlidingTextTabStrip2.Q = i3;
        scrollSlidingTextTabStrip2.updateColors();
        this.actionBar.addView(this.h, tzg.e(-1, 44, 83));
        this.h.setDelegate(new kc5(this, (byte) 18));
        this.y = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        hq8 hq8Var = new hq8(this, context);
        this.fragmentView = hq8Var;
        hq8Var.setWillNotDraw(false);
        bq8 bq8Var = this.a;
        bq8Var.setParentFragment(this);
        b14 b14Var = bq8Var.h0;
        this.d = b14Var;
        b14Var.setSizeNotifierLayout(hq8Var);
        for (int i4 = 0; i4 < 4; i4++) {
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        view = bq8Var.g0;
                    } else {
                        view = bq8Var.f0;
                    }
                } else {
                    view = bq8Var.e0;
                }
            } else {
                view = bq8Var.d0;
            }
            ((ViewGroup) view.getParent()).removeView(view);
        }
        FrameLayout frameLayout = bq8Var.d0;
        af6 af6Var = bq8Var.e0;
        wb wbVar = bq8Var.f0;
        View view2 = bq8Var.g0;
        b14 b14Var2 = bq8Var.h0;
        bq8 bq8Var2 = this.b;
        bq8Var2.d0 = frameLayout;
        bq8Var2.e0 = af6Var;
        bq8Var2.h0 = b14Var2;
        bq8Var2.f0 = wbVar;
        bq8Var2.g0 = view2;
        bq8Var2.u0 = false;
        bq8Var2.setParentFragment(this);
        int i5 = 0;
        while (true) {
            iq8VarArr = this.n;
            if (i5 >= iq8VarArr.length) {
                break;
            }
            iq8 iq8Var = new iq8(this, context);
            iq8VarArr[i5] = iq8Var;
            float f2 = f;
            hq8Var.addView(iq8Var, tzg.c(-1.0f, -1));
            if (i5 == 0) {
                iq8 iq8Var2 = iq8VarArr[i5];
                iq8Var2.a = bq8Var;
                iq8Var2.d = bq8Var.O;
            } else if (i5 == 1) {
                iq8 iq8Var3 = iq8VarArr[i5];
                iq8Var3.a = bq8Var2;
                iq8Var3.d = bq8Var2.O;
                iq8Var3.setVisibility(8);
            }
            iq8VarArr[i5].d.setScrollingTouchSlop(1);
            iq8 iq8Var4 = iq8VarArr[i5];
            iq8Var4.b = (FrameLayout) iq8Var4.a.getFragmentView();
            iq8VarArr[i5].d.setClipToPadding(false);
            iq8 iq8Var5 = iq8VarArr[i5];
            iq8Var5.c = iq8Var5.a.getActionBar();
            iq8 iq8Var6 = iq8VarArr[i5];
            iq8Var6.addView(iq8Var6.b, tzg.c(-1.0f, -1));
            iq8 iq8Var7 = iq8VarArr[i5];
            iq8Var7.addView(iq8Var7.c, tzg.c(-2.0f, -1));
            iq8VarArr[i5].c.setVisibility(8);
            iq8VarArr[i5].d.setOnScrollListener(new cm1(this, iq8VarArr[i5].d.getOnScrollListener(), (byte) 6));
            i5++;
            f = f2;
        }
        float f3 = f;
        hq8Var.addView(this.actionBar, tzg.c(-2.0f, -1));
        hq8Var.addView(bq8Var.d0, tzg.e(-1, 48, 83));
        hq8Var.addView(bq8Var.e0, tzg.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        hq8Var.addView(bq8Var.f0, tzg.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip3 = this.h;
        if (scrollSlidingTextTabStrip3 != null) {
            scrollSlidingTextTabStrip3.a(0, qo6.M0(2131748912, null), null);
            this.h.a(1, qo6.M0(2131750348, null), null);
            this.h.setVisibility(0);
            this.actionBar.setExtraHeight(an.M(f3));
            int currentTabId = this.h.getCurrentTabId();
            if (currentTabId >= 0) {
                iq8VarArr[0].e = currentTabId;
            }
            this.h.c();
        }
        w0(false);
        if (this.h.getCurrentTabId() != this.h.getFirstTabId()) {
            z = false;
        }
        this.e = z;
        if (an.B(ord.v0(null, ord.b5, false)) >= 0.721f) {
            View view3 = this.fragmentView;
            view3.setSystemUiVisibility(view3.getSystemUiVisibility() | 8192);
        }
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.b5));
        arrayList.add(new ssd(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.Ge));
        arrayList.add(new ssd(this.c.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.d5));
        int i = ord.S9;
        arrayList.add(new ssd(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.T9));
        arrayList.add(new ssd(this.h.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.C5));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.h.getSelectorDrawable()}, (rsd) null, i));
        arrayList.addAll(this.a.getThemeDescriptions());
        arrayList.addAll(this.b.getThemeDescriptions());
        return arrayList;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return this.e;
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        bq8 bq8Var = this.a;
        if (bq8Var != null) {
            bq8Var.onConfigurationChanged(configuration);
        }
        bq8 bq8Var2 = this.b;
        if (bq8Var2 != null) {
            bq8Var2.onConfigurationChanged(configuration);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        bq8 bq8Var = this.a;
        if (bq8Var != null) {
            bq8Var.onFragmentDestroy();
        }
        bq8 bq8Var2 = this.b;
        if (bq8Var2 != null) {
            bq8Var2.onFragmentDestroy();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        bq8 bq8Var = this.a;
        if (bq8Var != null) {
            bq8Var.onPause();
        }
        bq8 bq8Var2 = this.b;
        if (bq8Var2 != null) {
            bq8Var2.onPause();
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
        bq8 bq8Var = this.a;
        if (bq8Var != null) {
            bq8Var.onResume();
        }
        bq8 bq8Var2 = this.b;
        if (bq8Var2 != null) {
            bq8Var2.onResume();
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
                this.c.getSearchField().setCursorColor(ord.v0(null, ord.d5, false));
            }
            if (this.fragmentView != null) {
                if (an.B(ord.v0(null, ord.b5, false)) >= 0.721f) {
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
            mk4.g(e, true);
        }
        try {
            bq8 bq8Var = this.a;
            if (bq8Var != null && bq8Var.fragmentView != null) {
                bq8Var.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
        try {
            bq8 bq8Var2 = this.b;
            if (bq8Var2 != null && bq8Var2.fragmentView != null) {
                bq8Var2.onThemeColorsChanged();
            }
        } catch (Exception e3) {
            mk4.g(e3, true);
        }
    }

    public final void u0(String str) {
        this.c.getSearchField().setText(str);
        this.c.getSearchField().setSelection(str.length());
        this.actionBar.H();
    }

    public final void v0(float f) {
        this.actionBar.setTranslationY(f);
        int i = 0;
        while (true) {
            iq8[] iq8VarArr = this.n;
            if (i < iq8VarArr.length) {
                iq8VarArr[i].d.setPinnedSectionOffsetY((int) f);
                i++;
            } else {
                this.fragmentView.invalidate();
                return;
            }
        }
    }

    public final void w0(boolean z) {
        iq8[] iq8VarArr;
        int i = 0;
        while (true) {
            iq8VarArr = this.n;
            if (i >= iq8VarArr.length) {
                break;
            }
            iq8VarArr[i].d.I0();
            i++;
        }
        iq8VarArr[z ? 1 : 0].d.getAdapter();
        iq8VarArr[z ? 1 : 0].d.setPinnedHeaderShadowDrawable(null);
        if (this.actionBar.getTranslationY() != 0.0f) {
            ((xh6) iq8VarArr[z ? 1 : 0].d.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
        }
    }
}
