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
public final class op8 extends e {
    public static final km3 H = new km3((byte) 2);
    public final gp8 a;
    public final gp8 b;
    public t7 c;
    public e14 d;
    public boolean e;
    public final Paint f;
    public ScrollSlidingTextTabStrip h;
    public final np8[] n;
    public AnimatorSet r;
    public boolean s;
    public boolean w;
    public boolean x;
    public int y;

    public op8(HashMap hashMap, ArrayList arrayList, int i, boolean z, wx1 wx1Var) {
        super(null);
        this.e = true;
        this.f = new Paint();
        this.n = new np8[2];
        this.a = new gp8(0, null, hashMap, arrayList, i, z, wx1Var, false);
        this.b = new gp8(1, null, hashMap, arrayList, i, z, wx1Var, false);
    }

    public static a j0(op8 op8Var) {
        return op8Var.actionBar;
    }

    public static a k0(op8 op8Var) {
        return op8Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        gp8 gp8Var = this.a;
        if (gp8Var != null) {
            gp8Var.addThemeColorKeys(hashSet);
        }
        gp8 gp8Var2 = this.b;
        if (gp8Var2 != null) {
            gp8Var2.addThemeColorKeys(hashSet);
        }
    }

    @Override
    public final View createView(Context context) {
        np8[] np8VarArr;
        View view;
        f8c.h(d7c.b5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = d7c.d5;
        f8c.l(aVar, 5, i, null);
        boolean z = true;
        f8c.l(this.actionBar, 1, i, null);
        f8c.l(this.actionBar, 3, d7c.C5, null);
        this.actionBar.setBackButtonImage(2131231249);
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null && ((ActionBarLayout) dx5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f = 44.0f;
        this.actionBar.setExtraHeight(cn.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new y46(this, (byte) 21));
        this.hasOwnBackground = true;
        t7 a = this.actionBar.z().a(0, 2131232517);
        a.N();
        a.L = new j40(this, (byte) 19);
        this.c = a;
        a.setSearchFieldHint(uo6.M0(2131745323, null));
        EditTextBoldCursor searchField = this.c.getSearchField();
        f8c.X(searchField, i, null);
        f8c.v(searchField, i, null);
        f8c.D(searchField, d7c.Ge, null);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.h = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.h;
        int i2 = d7c.S9;
        int i3 = d7c.T9;
        scrollSlidingTextTabStrip2.P = i2;
        scrollSlidingTextTabStrip2.Q = i3;
        scrollSlidingTextTabStrip2.updateColors();
        this.actionBar.addView(this.h, eff.e(-1, 44, 83));
        this.h.setDelegate(new jo4(this, (byte) 27));
        this.y = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        mp8 mp8Var = new mp8(this, context);
        this.fragmentView = mp8Var;
        mp8Var.setWillNotDraw(false);
        gp8 gp8Var = this.a;
        gp8Var.setParentFragment(this);
        e14 e14Var = gp8Var.h0;
        this.d = e14Var;
        e14Var.setSizeNotifierLayout(mp8Var);
        for (int i4 = 0; i4 < 4; i4++) {
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        view = gp8Var.g0;
                    } else {
                        view = gp8Var.f0;
                    }
                } else {
                    view = gp8Var.e0;
                }
            } else {
                view = gp8Var.d0;
            }
            ((ViewGroup) view.getParent()).removeView(view);
        }
        FrameLayout frameLayout = gp8Var.d0;
        ff6 ff6Var = gp8Var.e0;
        wb wbVar = gp8Var.f0;
        View view2 = gp8Var.g0;
        e14 e14Var2 = gp8Var.h0;
        gp8 gp8Var2 = this.b;
        gp8Var2.d0 = frameLayout;
        gp8Var2.e0 = ff6Var;
        gp8Var2.h0 = e14Var2;
        gp8Var2.f0 = wbVar;
        gp8Var2.g0 = view2;
        gp8Var2.u0 = false;
        gp8Var2.setParentFragment(this);
        int i5 = 0;
        while (true) {
            np8VarArr = this.n;
            if (i5 >= np8VarArr.length) {
                break;
            }
            np8 np8Var = new np8(this, context);
            np8VarArr[i5] = np8Var;
            float f2 = f;
            mp8Var.addView(np8Var, eff.c(-1.0f, -1));
            if (i5 == 0) {
                np8 np8Var2 = np8VarArr[i5];
                np8Var2.a = gp8Var;
                np8Var2.d = gp8Var.O;
            } else if (i5 == 1) {
                np8 np8Var3 = np8VarArr[i5];
                np8Var3.a = gp8Var2;
                np8Var3.d = gp8Var2.O;
                np8Var3.setVisibility(8);
            }
            np8VarArr[i5].d.setScrollingTouchSlop(1);
            np8 np8Var4 = np8VarArr[i5];
            np8Var4.b = (FrameLayout) np8Var4.a.getFragmentView();
            np8VarArr[i5].d.setClipToPadding(false);
            np8 np8Var5 = np8VarArr[i5];
            np8Var5.c = np8Var5.a.getActionBar();
            np8 np8Var6 = np8VarArr[i5];
            np8Var6.addView(np8Var6.b, eff.c(-1.0f, -1));
            np8 np8Var7 = np8VarArr[i5];
            np8Var7.addView(np8Var7.c, eff.c(-2.0f, -1));
            np8VarArr[i5].c.setVisibility(8);
            np8VarArr[i5].d.setOnScrollListener(new gm1(this, np8VarArr[i5].d.getOnScrollListener(), (byte) 6));
            i5++;
            f = f2;
        }
        float f3 = f;
        mp8Var.addView(this.actionBar, eff.c(-2.0f, -1));
        mp8Var.addView(gp8Var.d0, eff.e(-1, 48, 83));
        mp8Var.addView(gp8Var.e0, eff.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        mp8Var.addView(gp8Var.f0, eff.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip3 = this.h;
        if (scrollSlidingTextTabStrip3 != null) {
            scrollSlidingTextTabStrip3.a(0, uo6.M0(2131748912, null), null);
            this.h.a(1, uo6.M0(2131750348, null), null);
            this.h.setVisibility(0);
            this.actionBar.setExtraHeight(cn.M(f3));
            int currentTabId = this.h.getCurrentTabId();
            if (currentTabId >= 0) {
                np8VarArr[0].e = currentTabId;
            }
            this.h.c();
        }
        w0(false);
        if (this.h.getCurrentTabId() != this.h.getFirstTabId()) {
            z = false;
        }
        this.e = z;
        if (cn.B(d7c.v0(null, d7c.b5, false)) >= 0.721f) {
            View view3 = this.fragmentView;
            view3.setSystemUiVisibility(view3.getSystemUiVisibility() | 8192);
        }
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.b5));
        arrayList.add(new h8c(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Ge));
        arrayList.add(new h8c(this.c.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.d5));
        int i = d7c.S9;
        arrayList.add(new h8c(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.T9));
        arrayList.add(new h8c(this.h.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.C5));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.h.getSelectorDrawable()}, (g8c) null, i));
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
        gp8 gp8Var = this.a;
        if (gp8Var != null) {
            gp8Var.onConfigurationChanged(configuration);
        }
        gp8 gp8Var2 = this.b;
        if (gp8Var2 != null) {
            gp8Var2.onConfigurationChanged(configuration);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        gp8 gp8Var = this.a;
        if (gp8Var != null) {
            gp8Var.onFragmentDestroy();
        }
        gp8 gp8Var2 = this.b;
        if (gp8Var2 != null) {
            gp8Var2.onFragmentDestroy();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        gp8 gp8Var = this.a;
        if (gp8Var != null) {
            gp8Var.onPause();
        }
        gp8 gp8Var2 = this.b;
        if (gp8Var2 != null) {
            gp8Var2.onPause();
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
        gp8 gp8Var = this.a;
        if (gp8Var != null) {
            gp8Var.onResume();
        }
        gp8 gp8Var2 = this.b;
        if (gp8Var2 != null) {
            gp8Var2.onResume();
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
                this.c.getSearchField().setCursorColor(d7c.v0(null, d7c.d5, false));
            }
            if (this.fragmentView != null) {
                if (cn.B(d7c.v0(null, d7c.b5, false)) >= 0.721f) {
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
            rk4.g(e, true);
        }
        try {
            gp8 gp8Var = this.a;
            if (gp8Var != null && gp8Var.fragmentView != null) {
                gp8Var.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
        try {
            gp8 gp8Var2 = this.b;
            if (gp8Var2 != null && gp8Var2.fragmentView != null) {
                gp8Var2.onThemeColorsChanged();
            }
        } catch (Exception e3) {
            rk4.g(e3, true);
        }
    }

    public final void t0(String str) {
        this.c.getSearchField().setText(str);
        this.c.getSearchField().setSelection(str.length());
        this.actionBar.I();
    }

    public final void v0(float f) {
        this.actionBar.setTranslationY(f);
        int i = 0;
        while (true) {
            np8[] np8VarArr = this.n;
            if (i < np8VarArr.length) {
                np8VarArr[i].d.setPinnedSectionOffsetY((int) f);
                i++;
            } else {
                this.fragmentView.invalidate();
                return;
            }
        }
    }

    public final void w0(boolean z) {
        np8[] np8VarArr;
        int i = 0;
        while (true) {
            np8VarArr = this.n;
            if (i >= np8VarArr.length) {
                break;
            }
            np8VarArr[i].d.I0();
            i++;
        }
        np8VarArr[z ? 1 : 0].d.getAdapter();
        np8VarArr[z ? 1 : 0].d.setPinnedHeaderShadowDrawable(null);
        if (this.actionBar.getTranslationY() != 0.0f) {
            ((bi6) np8VarArr[z ? 1 : 0].d.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
        }
    }
}
