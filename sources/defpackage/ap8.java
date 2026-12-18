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
public final class ap8 extends e {
    public static final il3 H = new il3((byte) 2);
    public final so8 a;
    public final so8 b;
    public t7 c;
    public yz3 d;
    public boolean e;
    public final Paint f;
    public ScrollSlidingTextTabStrip h;
    public final zo8[] n;
    public AnimatorSet r;
    public boolean s;
    public boolean w;
    public boolean x;
    public int y;

    public ap8(HashMap hashMap, ArrayList arrayList, int i, boolean z, zw1 zw1Var) {
        super(null);
        this.e = true;
        this.f = new Paint();
        this.n = new zo8[2];
        this.a = new so8(0, null, hashMap, arrayList, i, z, zw1Var, false);
        this.b = new so8(1, null, hashMap, arrayList, i, z, zw1Var, false);
    }

    public static a j0(ap8 ap8Var) {
        return ap8Var.actionBar;
    }

    public static a k0(ap8 ap8Var) {
        return ap8Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        so8 so8Var = this.a;
        if (so8Var != null) {
            so8Var.addThemeColorKeys(hashSet);
        }
        so8 so8Var2 = this.b;
        if (so8Var2 != null) {
            so8Var2.addThemeColorKeys(hashSet);
        }
    }

    @Override
    public final View createView(Context context) {
        zo8[] zo8VarArr;
        View view;
        m7c.h(j6c.b5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = j6c.d5;
        m7c.l(aVar, 5, i, null);
        boolean z = true;
        m7c.l(this.actionBar, 1, i, null);
        m7c.l(this.actionBar, 3, j6c.C5, null);
        this.actionBar.setBackButtonImage(2131231248);
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && ((ActionBarLayout) aw5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f = 44.0f;
        this.actionBar.setExtraHeight(cm.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new t36(this, (byte) 22));
        this.hasOwnBackground = true;
        t7 a = this.actionBar.w().a(0, 2131232516);
        a.N();
        a.L = new i30(this, (byte) 19);
        this.c = a;
        a.setSearchFieldHint(on6.M0(2131745365, null));
        EditTextBoldCursor searchField = this.c.getSearchField();
        m7c.X(searchField, i, null);
        m7c.v(searchField, i, null);
        m7c.D(searchField, j6c.Ge, null);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.h = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.h;
        int i2 = j6c.S9;
        int i3 = j6c.T9;
        scrollSlidingTextTabStrip2.P = i2;
        scrollSlidingTextTabStrip2.Q = i3;
        scrollSlidingTextTabStrip2.updateColors();
        this.actionBar.addView(this.h, zdf.e(-1, 44, 83));
        this.h.setDelegate(new hn4(this, (byte) 26));
        this.y = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        yo8 yo8Var = new yo8(this, context);
        this.fragmentView = yo8Var;
        yo8Var.setWillNotDraw(false);
        so8 so8Var = this.a;
        so8Var.setParentFragment(this);
        yz3 yz3Var = so8Var.h0;
        this.d = yz3Var;
        yz3Var.setSizeNotifierLayout(yo8Var);
        for (int i4 = 0; i4 < 4; i4++) {
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        view = so8Var.g0;
                    } else {
                        view = so8Var.f0;
                    }
                } else {
                    view = so8Var.e0;
                }
            } else {
                view = so8Var.d0;
            }
            ((ViewGroup) view.getParent()).removeView(view);
        }
        FrameLayout frameLayout = so8Var.d0;
        la6 la6Var = so8Var.e0;
        wb wbVar = so8Var.f0;
        View view2 = so8Var.g0;
        yz3 yz3Var2 = so8Var.h0;
        so8 so8Var2 = this.b;
        so8Var2.d0 = frameLayout;
        so8Var2.e0 = la6Var;
        so8Var2.h0 = yz3Var2;
        so8Var2.f0 = wbVar;
        so8Var2.g0 = view2;
        so8Var2.u0 = false;
        so8Var2.setParentFragment(this);
        int i5 = 0;
        while (true) {
            zo8VarArr = this.n;
            if (i5 >= zo8VarArr.length) {
                break;
            }
            zo8 zo8Var = new zo8(this, context);
            zo8VarArr[i5] = zo8Var;
            float f2 = f;
            yo8Var.addView(zo8Var, zdf.c(-1.0f, -1));
            if (i5 == 0) {
                zo8 zo8Var2 = zo8VarArr[i5];
                zo8Var2.a = so8Var;
                zo8Var2.d = so8Var.O;
            } else if (i5 == 1) {
                zo8 zo8Var3 = zo8VarArr[i5];
                zo8Var3.a = so8Var2;
                zo8Var3.d = so8Var2.O;
                zo8Var3.setVisibility(8);
            }
            zo8VarArr[i5].d.setScrollingTouchSlop(1);
            zo8 zo8Var4 = zo8VarArr[i5];
            zo8Var4.b = (FrameLayout) zo8Var4.a.getFragmentView();
            zo8VarArr[i5].d.setClipToPadding(false);
            zo8 zo8Var5 = zo8VarArr[i5];
            zo8Var5.c = zo8Var5.a.getActionBar();
            zo8 zo8Var6 = zo8VarArr[i5];
            zo8Var6.addView(zo8Var6.b, zdf.c(-1.0f, -1));
            zo8 zo8Var7 = zo8VarArr[i5];
            zo8Var7.addView(zo8Var7.c, zdf.c(-2.0f, -1));
            zo8VarArr[i5].c.setVisibility(8);
            zo8VarArr[i5].d.setOnScrollListener(new kl1(this, zo8VarArr[i5].d.getOnScrollListener(), (byte) 6));
            i5++;
            f = f2;
        }
        float f3 = f;
        yo8Var.addView(this.actionBar, zdf.c(-2.0f, -1));
        yo8Var.addView(so8Var.d0, zdf.e(-1, 48, 83));
        yo8Var.addView(so8Var.e0, zdf.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        yo8Var.addView(so8Var.f0, zdf.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip3 = this.h;
        if (scrollSlidingTextTabStrip3 != null) {
            scrollSlidingTextTabStrip3.a(0, on6.M0(2131748955, null), null);
            this.h.a(1, on6.M0(2131750395, null), null);
            this.h.setVisibility(0);
            this.actionBar.setExtraHeight(cm.M(f3));
            int currentTabId = this.h.getCurrentTabId();
            if (currentTabId >= 0) {
                zo8VarArr[0].e = currentTabId;
            }
            this.h.c();
        }
        v0(false);
        if (this.h.getCurrentTabId() != this.h.getFirstTabId()) {
            z = false;
        }
        this.e = z;
        if (cm.B(j6c.v0(null, j6c.b5, false)) >= 0.721f) {
            View view3 = this.fragmentView;
            view3.setSystemUiVisibility(view3.getSystemUiVisibility() | 8192);
        }
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.b5));
        arrayList.add(new o7c(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Ge));
        arrayList.add(new o7c(this.c.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.d5));
        int i = j6c.S9;
        arrayList.add(new o7c(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.T9));
        arrayList.add(new o7c(this.h.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.C5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.h.getSelectorDrawable()}, (n7c) null, i));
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
        so8 so8Var = this.a;
        if (so8Var != null) {
            so8Var.onConfigurationChanged(configuration);
        }
        so8 so8Var2 = this.b;
        if (so8Var2 != null) {
            so8Var2.onConfigurationChanged(configuration);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        so8 so8Var = this.a;
        if (so8Var != null) {
            so8Var.onFragmentDestroy();
        }
        so8 so8Var2 = this.b;
        if (so8Var2 != null) {
            so8Var2.onFragmentDestroy();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        so8 so8Var = this.a;
        if (so8Var != null) {
            so8Var.onPause();
        }
        so8 so8Var2 = this.b;
        if (so8Var2 != null) {
            so8Var2.onPause();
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
        so8 so8Var = this.a;
        if (so8Var != null) {
            so8Var.onResume();
        }
        so8 so8Var2 = this.b;
        if (so8Var2 != null) {
            so8Var2.onResume();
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
                this.c.getSearchField().setCursorColor(j6c.v0(null, j6c.d5, false));
            }
            if (this.fragmentView != null) {
                if (cm.B(j6c.v0(null, j6c.b5, false)) >= 0.721f) {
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
            pj4.g(e, true);
        }
        try {
            so8 so8Var = this.a;
            if (so8Var != null && so8Var.fragmentView != null) {
                so8Var.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
        try {
            so8 so8Var2 = this.b;
            if (so8Var2 != null && so8Var2.fragmentView != null) {
                so8Var2.onThemeColorsChanged();
            }
        } catch (Exception e3) {
            pj4.g(e3, true);
        }
    }

    public final void t0(String str) {
        this.c.getSearchField().setText(str);
        this.c.getSearchField().setSelection(str.length());
        this.actionBar.F();
    }

    public final void u0(float f) {
        this.actionBar.setTranslationY(f);
        int i = 0;
        while (true) {
            zo8[] zo8VarArr = this.n;
            if (i < zo8VarArr.length) {
                zo8VarArr[i].d.setPinnedSectionOffsetY((int) f);
                i++;
            } else {
                this.fragmentView.invalidate();
                return;
            }
        }
    }

    public final void v0(boolean z) {
        zo8[] zo8VarArr;
        int i = 0;
        while (true) {
            zo8VarArr = this.n;
            if (i >= zo8VarArr.length) {
                break;
            }
            zo8VarArr[i].d.I0();
            i++;
        }
        zo8VarArr[z ? 1 : 0].d.getAdapter();
        zo8VarArr[z ? 1 : 0].d.setPinnedHeaderShadowDrawable(null);
        if (this.actionBar.getTranslationY() != 0.0f) {
            ((ug6) zo8VarArr[z ? 1 : 0].d.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
        }
    }
}
