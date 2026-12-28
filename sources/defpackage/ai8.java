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
public final class ai8 extends e {
    public static final hj3 H = new hj3((byte) 2);
    public final sh8 a;
    public final sh8 b;
    public r7 c;
    public zx3 d;
    public boolean e;
    public final Paint f;
    public ScrollSlidingTextTabStrip h;
    public final zh8[] n;
    public AnimatorSet r;
    public boolean s;
    public boolean w;
    public boolean x;
    public int y;

    public ai8(HashMap hashMap, ArrayList arrayList, int i, boolean z, yv1 yv1Var) {
        super(null);
        this.e = true;
        this.f = new Paint();
        this.n = new zh8[2];
        this.a = new sh8(0, null, hashMap, arrayList, i, z, yv1Var, false);
        this.b = new sh8(1, null, hashMap, arrayList, i, z, yv1Var, false);
    }

    public static a k0(ai8 ai8Var) {
        return ai8Var.actionBar;
    }

    public static a l0(ai8 ai8Var) {
        return ai8Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        sh8 sh8Var = this.a;
        if (sh8Var != null) {
            sh8Var.addThemeColorKeys(hashSet);
        }
        sh8 sh8Var2 = this.b;
        if (sh8Var2 != null) {
            sh8Var2.addThemeColorKeys(hashSet);
        }
    }

    @Override
    public final View createView(Context context) {
        zh8[] zh8VarArr;
        View view;
        cke.h(aje.b5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = aje.d5;
        cke.l(aVar, 5, i, null);
        boolean z = true;
        cke.l(this.actionBar, 1, i, null);
        cke.l(this.actionBar, 3, aje.C5, null);
        this.actionBar.setBackButtonImage(2131231249);
        jr5 jr5Var = this.parentLayout;
        if (jr5Var != null && ((ActionBarLayout) jr5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f = 44.0f;
        this.actionBar.setExtraHeight(nm.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new fz5(this, (byte) 23));
        this.hasOwnBackground = true;
        r7 a = this.actionBar.y().a(0, 2131232517);
        a.N();
        a.L = new s30(this, (byte) 19);
        this.c = a;
        a.setSearchFieldHint(ki6.M0(2131745323, null));
        EditTextBoldCursor searchField = this.c.getSearchField();
        cke.X(searchField, i, null);
        cke.v(searchField, i, null);
        cke.D(searchField, aje.Ge, null);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.h = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.h;
        int i2 = aje.S9;
        int i3 = aje.T9;
        scrollSlidingTextTabStrip2.P = i2;
        scrollSlidingTextTabStrip2.Q = i3;
        scrollSlidingTextTabStrip2.updateColors();
        this.actionBar.addView(this.h, nqh.e(-1, 44, 83));
        this.h.setDelegate(new p77(this, (byte) 9));
        this.y = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        yh8 yh8Var = new yh8(this, context);
        this.fragmentView = yh8Var;
        yh8Var.setWillNotDraw(false);
        sh8 sh8Var = this.a;
        sh8Var.setParentFragment(this);
        zx3 zx3Var = sh8Var.h0;
        this.d = zx3Var;
        zx3Var.setSizeNotifierLayout(yh8Var);
        for (int i4 = 0; i4 < 4; i4++) {
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        view = sh8Var.g0;
                    } else {
                        view = sh8Var.f0;
                    }
                } else {
                    view = sh8Var.e0;
                }
            } else {
                view = sh8Var.d0;
            }
            ((ViewGroup) view.getParent()).removeView(view);
        }
        FrameLayout frameLayout = sh8Var.d0;
        sx5 sx5Var = sh8Var.e0;
        ub ubVar = sh8Var.f0;
        View view2 = sh8Var.g0;
        zx3 zx3Var2 = sh8Var.h0;
        sh8 sh8Var2 = this.b;
        sh8Var2.d0 = frameLayout;
        sh8Var2.e0 = sx5Var;
        sh8Var2.h0 = zx3Var2;
        sh8Var2.f0 = ubVar;
        sh8Var2.g0 = view2;
        sh8Var2.u0 = false;
        sh8Var2.setParentFragment(this);
        int i5 = 0;
        while (true) {
            zh8VarArr = this.n;
            if (i5 >= zh8VarArr.length) {
                break;
            }
            zh8 zh8Var = new zh8(this, context);
            zh8VarArr[i5] = zh8Var;
            float f2 = f;
            yh8Var.addView(zh8Var, nqh.c(-1.0f, -1));
            if (i5 == 0) {
                zh8 zh8Var2 = zh8VarArr[i5];
                zh8Var2.a = sh8Var;
                zh8Var2.d = sh8Var.O;
            } else if (i5 == 1) {
                zh8 zh8Var3 = zh8VarArr[i5];
                zh8Var3.a = sh8Var2;
                zh8Var3.d = sh8Var2.O;
                zh8Var3.setVisibility(8);
            }
            zh8VarArr[i5].d.setScrollingTouchSlop(1);
            zh8 zh8Var4 = zh8VarArr[i5];
            zh8Var4.b = (FrameLayout) zh8Var4.a.getFragmentView();
            zh8VarArr[i5].d.setClipToPadding(false);
            zh8 zh8Var5 = zh8VarArr[i5];
            zh8Var5.c = zh8Var5.a.getActionBar();
            zh8 zh8Var6 = zh8VarArr[i5];
            zh8Var6.addView(zh8Var6.b, nqh.c(-1.0f, -1));
            zh8 zh8Var7 = zh8VarArr[i5];
            zh8Var7.addView(zh8Var7.c, nqh.c(-2.0f, -1));
            zh8VarArr[i5].c.setVisibility(8);
            zh8VarArr[i5].d.setOnScrollListener(new rk1(this, zh8VarArr[i5].d.getOnScrollListener(), (byte) 7));
            i5++;
            f = f2;
        }
        float f3 = f;
        yh8Var.addView(this.actionBar, nqh.c(-2.0f, -1));
        yh8Var.addView(sh8Var.d0, nqh.e(-1, 48, 83));
        yh8Var.addView(sh8Var.e0, nqh.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        yh8Var.addView(sh8Var.f0, nqh.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip3 = this.h;
        if (scrollSlidingTextTabStrip3 != null) {
            scrollSlidingTextTabStrip3.a(0, ki6.M0(2131748912, null), null);
            this.h.a(1, ki6.M0(2131750348, null), null);
            this.h.setVisibility(0);
            this.actionBar.setExtraHeight(nm.M(f3));
            int currentTabId = this.h.getCurrentTabId();
            if (currentTabId >= 0) {
                zh8VarArr[0].e = currentTabId;
            }
            this.h.c();
        }
        w0(false);
        if (this.h.getCurrentTabId() != this.h.getFirstTabId()) {
            z = false;
        }
        this.e = z;
        if (nm.B(aje.v0(null, aje.b5, false)) >= 0.721f) {
            View view3 = this.fragmentView;
            view3.setSystemUiVisibility(view3.getSystemUiVisibility() | 8192);
        }
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.b5));
        arrayList.add(new eke(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.Ge));
        arrayList.add(new eke(this.c.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.d5));
        int i = aje.S9;
        arrayList.add(new eke(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.T9));
        arrayList.add(new eke(this.h.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.C5));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.h.getSelectorDrawable()}, (dke) null, i));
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
        sh8 sh8Var = this.a;
        if (sh8Var != null) {
            sh8Var.onConfigurationChanged(configuration);
        }
        sh8 sh8Var2 = this.b;
        if (sh8Var2 != null) {
            sh8Var2.onConfigurationChanged(configuration);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        sh8 sh8Var = this.a;
        if (sh8Var != null) {
            sh8Var.onFragmentDestroy();
        }
        sh8 sh8Var2 = this.b;
        if (sh8Var2 != null) {
            sh8Var2.onFragmentDestroy();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        sh8 sh8Var = this.a;
        if (sh8Var != null) {
            sh8Var.onPause();
        }
        sh8 sh8Var2 = this.b;
        if (sh8Var2 != null) {
            sh8Var2.onPause();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        r7 r7Var = this.c;
        if (r7Var != null) {
            r7Var.G(true);
            getParentActivity().getWindow().setSoftInputMode(32);
        }
        sh8 sh8Var = this.a;
        if (sh8Var != null) {
            sh8Var.onResume();
        }
        sh8 sh8Var2 = this.b;
        if (sh8Var2 != null) {
            sh8Var2.onResume();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        int i;
        try {
            super.onThemeColorsChanged();
            r7 r7Var = this.c;
            boolean z = false;
            if (r7Var != null && r7Var.getSearchField() != null) {
                this.c.getSearchField().setCursorColor(aje.v0(null, aje.d5, false));
            }
            if (this.fragmentView != null) {
                if (nm.B(aje.v0(null, aje.b5, false)) >= 0.721f) {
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
            tg4.g(e, true);
        }
        try {
            sh8 sh8Var = this.a;
            if (sh8Var != null && sh8Var.fragmentView != null) {
                sh8Var.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
        try {
            sh8 sh8Var2 = this.b;
            if (sh8Var2 != null && sh8Var2.fragmentView != null) {
                sh8Var2.onThemeColorsChanged();
            }
        } catch (Exception e3) {
            tg4.g(e3, true);
        }
    }

    public final void u0(String str) {
        this.c.getSearchField().setText(str);
        this.c.getSearchField().setSelection(str.length());
        this.actionBar.I();
    }

    public final void v0(float f) {
        this.actionBar.setTranslationY(f);
        int i = 0;
        while (true) {
            zh8[] zh8VarArr = this.n;
            if (i < zh8VarArr.length) {
                zh8VarArr[i].d.setPinnedSectionOffsetY((int) f);
                i++;
            } else {
                this.fragmentView.invalidate();
                return;
            }
        }
    }

    public final void w0(boolean z) {
        zh8[] zh8VarArr;
        int i = 0;
        while (true) {
            zh8VarArr = this.n;
            if (i >= zh8VarArr.length) {
                break;
            }
            zh8VarArr[i].d.I0();
            i++;
        }
        zh8VarArr[z ? 1 : 0].d.getAdapter();
        zh8VarArr[z ? 1 : 0].d.setPinnedHeaderShadowDrawable(null);
        if (this.actionBar.getTranslationY() != 0.0f) {
            ((tb6) zh8VarArr[z ? 1 : 0].d.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
        }
    }
}
