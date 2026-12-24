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
public final class oq8 extends e {
    public static final mm3 H = new mm3((byte) 2);
    public final gq8 a;
    public final gq8 b;
    public t7 c;
    public g14 d;
    public boolean e;
    public final Paint f;
    public ScrollSlidingTextTabStrip h;
    public final nq8[] n;
    public AnimatorSet r;
    public boolean s;
    public boolean w;
    public boolean x;
    public int y;

    public oq8(HashMap hashMap, ArrayList arrayList, int i, boolean z, yx1 yx1Var) {
        super(null);
        this.e = true;
        this.f = new Paint();
        this.n = new nq8[2];
        this.a = new gq8(0, null, hashMap, arrayList, i, z, yx1Var, false);
        this.b = new gq8(1, null, hashMap, arrayList, i, z, yx1Var, false);
    }

    public static a j0(oq8 oq8Var) {
        return oq8Var.actionBar;
    }

    public static a k0(oq8 oq8Var) {
        return oq8Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        gq8 gq8Var = this.a;
        if (gq8Var != null) {
            gq8Var.addThemeColorKeys(hashSet);
        }
        gq8 gq8Var2 = this.b;
        if (gq8Var2 != null) {
            gq8Var2.addThemeColorKeys(hashSet);
        }
    }

    @Override
    public final View createView(Context context) {
        nq8[] nq8VarArr;
        View view;
        n9c.h(l8c.b5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = l8c.d5;
        n9c.l(aVar, 5, i, null);
        boolean z = true;
        n9c.l(this.actionBar, 1, i, null);
        n9c.l(this.actionBar, 3, l8c.C5, null);
        this.actionBar.setBackButtonImage(2131231249);
        hx5 hx5Var = this.parentLayout;
        if (hx5Var != null && ((ActionBarLayout) hx5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f = 44.0f;
        this.actionBar.setExtraHeight(cn.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new b56(this, (byte) 22));
        this.hasOwnBackground = true;
        t7 a = this.actionBar.y().a(0, 2131232517);
        a.N();
        a.L = new j40(this, (byte) 19);
        this.c = a;
        a.setSearchFieldHint(xo6.M0(2131745320, null));
        EditTextBoldCursor searchField = this.c.getSearchField();
        n9c.X(searchField, i, null);
        n9c.v(searchField, i, null);
        n9c.D(searchField, l8c.Ge, null);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.h = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.h;
        int i2 = l8c.S9;
        int i3 = l8c.T9;
        scrollSlidingTextTabStrip2.P = i2;
        scrollSlidingTextTabStrip2.Q = i3;
        scrollSlidingTextTabStrip2.updateColors();
        this.actionBar.addView(this.h, mgf.e(-1, 44, 83));
        this.h.setDelegate(new lo4(this, (byte) 27));
        this.y = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        mq8 mq8Var = new mq8(this, context);
        this.fragmentView = mq8Var;
        mq8Var.setWillNotDraw(false);
        gq8 gq8Var = this.a;
        gq8Var.setParentFragment(this);
        g14 g14Var = gq8Var.h0;
        this.d = g14Var;
        g14Var.setSizeNotifierLayout(mq8Var);
        for (int i4 = 0; i4 < 4; i4++) {
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        view = gq8Var.g0;
                    } else {
                        view = gq8Var.f0;
                    }
                } else {
                    view = gq8Var.e0;
                }
            } else {
                view = gq8Var.d0;
            }
            ((ViewGroup) view.getParent()).removeView(view);
        }
        FrameLayout frameLayout = gq8Var.d0;
        if6 if6Var = gq8Var.e0;
        wb wbVar = gq8Var.f0;
        View view2 = gq8Var.g0;
        g14 g14Var2 = gq8Var.h0;
        gq8 gq8Var2 = this.b;
        gq8Var2.d0 = frameLayout;
        gq8Var2.e0 = if6Var;
        gq8Var2.h0 = g14Var2;
        gq8Var2.f0 = wbVar;
        gq8Var2.g0 = view2;
        gq8Var2.u0 = false;
        gq8Var2.setParentFragment(this);
        int i5 = 0;
        while (true) {
            nq8VarArr = this.n;
            if (i5 >= nq8VarArr.length) {
                break;
            }
            nq8 nq8Var = new nq8(this, context);
            nq8VarArr[i5] = nq8Var;
            float f2 = f;
            mq8Var.addView(nq8Var, mgf.c(-1.0f, -1));
            if (i5 == 0) {
                nq8 nq8Var2 = nq8VarArr[i5];
                nq8Var2.a = gq8Var;
                nq8Var2.d = gq8Var.O;
            } else if (i5 == 1) {
                nq8 nq8Var3 = nq8VarArr[i5];
                nq8Var3.a = gq8Var2;
                nq8Var3.d = gq8Var2.O;
                nq8Var3.setVisibility(8);
            }
            nq8VarArr[i5].d.setScrollingTouchSlop(1);
            nq8 nq8Var4 = nq8VarArr[i5];
            nq8Var4.b = (FrameLayout) nq8Var4.a.getFragmentView();
            nq8VarArr[i5].d.setClipToPadding(false);
            nq8 nq8Var5 = nq8VarArr[i5];
            nq8Var5.c = nq8Var5.a.getActionBar();
            nq8 nq8Var6 = nq8VarArr[i5];
            nq8Var6.addView(nq8Var6.b, mgf.c(-1.0f, -1));
            nq8 nq8Var7 = nq8VarArr[i5];
            nq8Var7.addView(nq8Var7.c, mgf.c(-2.0f, -1));
            nq8VarArr[i5].c.setVisibility(8);
            nq8VarArr[i5].d.setOnScrollListener(new im1(this, nq8VarArr[i5].d.getOnScrollListener(), (byte) 6));
            i5++;
            f = f2;
        }
        float f3 = f;
        mq8Var.addView(this.actionBar, mgf.c(-2.0f, -1));
        mq8Var.addView(gq8Var.d0, mgf.e(-1, 48, 83));
        mq8Var.addView(gq8Var.e0, mgf.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        mq8Var.addView(gq8Var.f0, mgf.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip3 = this.h;
        if (scrollSlidingTextTabStrip3 != null) {
            scrollSlidingTextTabStrip3.a(0, xo6.M0(2131748909, null), null);
            this.h.a(1, xo6.M0(2131750349, null), null);
            this.h.setVisibility(0);
            this.actionBar.setExtraHeight(cn.M(f3));
            int currentTabId = this.h.getCurrentTabId();
            if (currentTabId >= 0) {
                nq8VarArr[0].e = currentTabId;
            }
            this.h.c();
        }
        w0(false);
        if (this.h.getCurrentTabId() != this.h.getFirstTabId()) {
            z = false;
        }
        this.e = z;
        if (cn.B(l8c.v0(null, l8c.b5, false)) >= 0.721f) {
            View view3 = this.fragmentView;
            view3.setSystemUiVisibility(view3.getSystemUiVisibility() | 8192);
        }
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p9c(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.b5));
        arrayList.add(new p9c(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Ge));
        arrayList.add(new p9c(this.c.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.d5));
        int i = l8c.S9;
        arrayList.add(new p9c(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.T9));
        arrayList.add(new p9c(this.h.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.C5));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.h.getSelectorDrawable()}, (o9c) null, i));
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
        gq8 gq8Var = this.a;
        if (gq8Var != null) {
            gq8Var.onConfigurationChanged(configuration);
        }
        gq8 gq8Var2 = this.b;
        if (gq8Var2 != null) {
            gq8Var2.onConfigurationChanged(configuration);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        gq8 gq8Var = this.a;
        if (gq8Var != null) {
            gq8Var.onFragmentDestroy();
        }
        gq8 gq8Var2 = this.b;
        if (gq8Var2 != null) {
            gq8Var2.onFragmentDestroy();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        gq8 gq8Var = this.a;
        if (gq8Var != null) {
            gq8Var.onPause();
        }
        gq8 gq8Var2 = this.b;
        if (gq8Var2 != null) {
            gq8Var2.onPause();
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
        gq8 gq8Var = this.a;
        if (gq8Var != null) {
            gq8Var.onResume();
        }
        gq8 gq8Var2 = this.b;
        if (gq8Var2 != null) {
            gq8Var2.onResume();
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
                this.c.getSearchField().setCursorColor(l8c.v0(null, l8c.d5, false));
            }
            if (this.fragmentView != null) {
                if (cn.B(l8c.v0(null, l8c.b5, false)) >= 0.721f) {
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
            tk4.g(e, true);
        }
        try {
            gq8 gq8Var = this.a;
            if (gq8Var != null && gq8Var.fragmentView != null) {
                gq8Var.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
        try {
            gq8 gq8Var2 = this.b;
            if (gq8Var2 != null && gq8Var2.fragmentView != null) {
                gq8Var2.onThemeColorsChanged();
            }
        } catch (Exception e3) {
            tk4.g(e3, true);
        }
    }

    public final void t0(String str) {
        this.c.getSearchField().setText(str);
        this.c.getSearchField().setSelection(str.length());
        this.actionBar.H();
    }

    public final void u0(float f) {
        this.actionBar.setTranslationY(f);
        int i = 0;
        while (true) {
            nq8[] nq8VarArr = this.n;
            if (i < nq8VarArr.length) {
                nq8VarArr[i].d.setPinnedSectionOffsetY((int) f);
                i++;
            } else {
                this.fragmentView.invalidate();
                return;
            }
        }
    }

    public final void w0(boolean z) {
        nq8[] nq8VarArr;
        int i = 0;
        while (true) {
            nq8VarArr = this.n;
            if (i >= nq8VarArr.length) {
                break;
            }
            nq8VarArr[i].d.I0();
            i++;
        }
        nq8VarArr[z ? 1 : 0].d.getAdapter();
        nq8VarArr[z ? 1 : 0].d.setPinnedHeaderShadowDrawable(null);
        if (this.actionBar.getTranslationY() != 0.0f) {
            ((di6) nq8VarArr[z ? 1 : 0].d.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
        }
    }
}
