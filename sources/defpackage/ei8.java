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
public final class ei8 extends e {
    public static final ti3 E = new ti3((byte) 2);
    public final wh8 a;
    public final wh8 b;
    public t7 c;
    public jx3 d;
    public boolean e;
    public final Paint f;
    public ScrollSlidingTextTabStrip h;
    public final di8[] n;
    public AnimatorSet r;
    public boolean s;
    public boolean w;
    public boolean x;
    public int y;

    public ei8(HashMap hashMap, ArrayList arrayList, int i, boolean z, gw1 gw1Var) {
        super(null);
        this.e = true;
        this.f = new Paint();
        this.n = new di8[2];
        this.a = new wh8(0, null, hashMap, arrayList, i, z, gw1Var, false);
        this.b = new wh8(1, null, hashMap, arrayList, i, z, gw1Var, false);
    }

    public static a d0(ei8 ei8Var) {
        return ei8Var.actionBar;
    }

    public static a e0(ei8 ei8Var) {
        return ei8Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        wh8 wh8Var = this.a;
        if (wh8Var != null) {
            wh8Var.addThemeColorKeys(hashSet);
        }
        wh8 wh8Var2 = this.b;
        if (wh8Var2 != null) {
            wh8Var2.addThemeColorKeys(hashSet);
        }
    }

    @Override
    public final View createView(Context context) {
        di8[] di8VarArr;
        View view;
        xyb.h(vxb.b5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = vxb.d5;
        xyb.l(aVar, 5, i, null);
        boolean z = true;
        xyb.l(this.actionBar, 1, i, null);
        xyb.l(this.actionBar, 3, vxb.C5, null);
        this.actionBar.setBackButtonImage(2131231246);
        dr5 dr5Var = this.parentLayout;
        if (dr5Var != null && ((ActionBarLayout) dr5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f = 44.0f;
        this.actionBar.setExtraHeight(bm.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new ly5(this, (byte) 21));
        this.hasOwnBackground = true;
        t7 a = this.actionBar.x().a(0, 2131232512);
        a.N();
        a.I = new y20(this, (byte) 19);
        this.c = a;
        a.setSearchFieldHint(fi6.M0(2131745401, null));
        EditTextBoldCursor searchField = this.c.getSearchField();
        xyb.X(searchField, i, null);
        xyb.v(searchField, i, null);
        xyb.D(searchField, vxb.Ge, null);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.h = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.h;
        int i2 = vxb.S9;
        int i3 = vxb.T9;
        scrollSlidingTextTabStrip2.M = i2;
        scrollSlidingTextTabStrip2.N = i3;
        scrollSlidingTextTabStrip2.updateColors();
        this.actionBar.addView(this.h, x2f.e(-1, 44, 83));
        this.h.setDelegate(new pd3(this, (byte) 28));
        this.y = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        ci8 ci8Var = new ci8(this, context);
        this.fragmentView = ci8Var;
        ci8Var.setWillNotDraw(false);
        wh8 wh8Var = this.a;
        wh8Var.setParentFragment(this);
        jx3 jx3Var = wh8Var.e0;
        this.d = jx3Var;
        jx3Var.setSizeNotifierLayout(ci8Var);
        for (int i4 = 0; i4 < 4; i4++) {
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        view = wh8Var.d0;
                    } else {
                        view = wh8Var.c0;
                    }
                } else {
                    view = wh8Var.b0;
                }
            } else {
                view = wh8Var.a0;
            }
            ((ViewGroup) view.getParent()).removeView(view);
        }
        FrameLayout frameLayout = wh8Var.a0;
        q86 q86Var = wh8Var.b0;
        wb wbVar = wh8Var.c0;
        View view2 = wh8Var.d0;
        jx3 jx3Var2 = wh8Var.e0;
        wh8 wh8Var2 = this.b;
        wh8Var2.a0 = frameLayout;
        wh8Var2.b0 = q86Var;
        wh8Var2.e0 = jx3Var2;
        wh8Var2.c0 = wbVar;
        wh8Var2.d0 = view2;
        wh8Var2.r0 = false;
        wh8Var2.setParentFragment(this);
        int i5 = 0;
        while (true) {
            di8VarArr = this.n;
            if (i5 >= di8VarArr.length) {
                break;
            }
            di8 di8Var = new di8(this, context);
            di8VarArr[i5] = di8Var;
            float f2 = f;
            ci8Var.addView(di8Var, x2f.c(-1.0f, -1));
            if (i5 == 0) {
                di8 di8Var2 = di8VarArr[i5];
                di8Var2.a = wh8Var;
                di8Var2.d = wh8Var.L;
            } else if (i5 == 1) {
                di8 di8Var3 = di8VarArr[i5];
                di8Var3.a = wh8Var2;
                di8Var3.d = wh8Var2.L;
                di8Var3.setVisibility(8);
            }
            di8VarArr[i5].d.setScrollingTouchSlop(1);
            di8 di8Var4 = di8VarArr[i5];
            di8Var4.b = (FrameLayout) di8Var4.a.getFragmentView();
            di8VarArr[i5].d.setClipToPadding(false);
            di8 di8Var5 = di8VarArr[i5];
            di8Var5.c = di8Var5.a.getActionBar();
            di8 di8Var6 = di8VarArr[i5];
            di8Var6.addView(di8Var6.b, x2f.c(-1.0f, -1));
            di8 di8Var7 = di8VarArr[i5];
            di8Var7.addView(di8Var7.c, x2f.c(-2.0f, -1));
            di8VarArr[i5].c.setVisibility(8);
            di8VarArr[i5].d.setOnScrollListener(new ok1(this, di8VarArr[i5].d.getOnScrollListener(), (byte) 6));
            i5++;
            f = f2;
        }
        float f3 = f;
        ci8Var.addView(this.actionBar, x2f.c(-2.0f, -1));
        ci8Var.addView(wh8Var.a0, x2f.e(-1, 48, 83));
        ci8Var.addView(wh8Var.b0, x2f.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        ci8Var.addView(wh8Var.c0, x2f.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip3 = this.h;
        if (scrollSlidingTextTabStrip3 != null) {
            scrollSlidingTextTabStrip3.a(0, fi6.M0(2131748991, null), null);
            this.h.a(1, fi6.M0(2131750419, null), null);
            this.h.setVisibility(0);
            this.actionBar.setExtraHeight(bm.M(f3));
            int currentTabId = this.h.getCurrentTabId();
            if (currentTabId >= 0) {
                di8VarArr[0].e = currentTabId;
            }
            this.h.c();
        }
        p0(false);
        if (this.h.getCurrentTabId() != this.h.getFirstTabId()) {
            z = false;
        }
        this.e = z;
        if (bm.B(vxb.v0(null, vxb.b5, false)) >= 0.721f) {
            View view3 = this.fragmentView;
            view3.setSystemUiVisibility(view3.getSystemUiVisibility() | 8192);
        }
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zyb(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.b5));
        arrayList.add(new zyb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Ge));
        arrayList.add(new zyb(this.c.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.d5));
        int i = vxb.S9;
        arrayList.add(new zyb(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (yyb) null, vxb.T9));
        arrayList.add(new zyb(this.h.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (yyb) null, vxb.C5));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.h.getSelectorDrawable()}, (yyb) null, i));
        arrayList.addAll(this.a.getThemeDescriptions());
        arrayList.addAll(this.b.getThemeDescriptions());
        return arrayList;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return this.e;
    }

    public final void n0(String str) {
        this.c.getSearchField().setText(str);
        this.c.getSearchField().setSelection(str.length());
        this.actionBar.H();
    }

    public final void o0(float f) {
        this.actionBar.setTranslationY(f);
        int i = 0;
        while (true) {
            di8[] di8VarArr = this.n;
            if (i < di8VarArr.length) {
                di8VarArr[i].d.setPinnedSectionOffsetY((int) f);
                i++;
            } else {
                this.fragmentView.invalidate();
                return;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        wh8 wh8Var = this.a;
        if (wh8Var != null) {
            wh8Var.onConfigurationChanged(configuration);
        }
        wh8 wh8Var2 = this.b;
        if (wh8Var2 != null) {
            wh8Var2.onConfigurationChanged(configuration);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        wh8 wh8Var = this.a;
        if (wh8Var != null) {
            wh8Var.onFragmentDestroy();
        }
        wh8 wh8Var2 = this.b;
        if (wh8Var2 != null) {
            wh8Var2.onFragmentDestroy();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        wh8 wh8Var = this.a;
        if (wh8Var != null) {
            wh8Var.onPause();
        }
        wh8 wh8Var2 = this.b;
        if (wh8Var2 != null) {
            wh8Var2.onPause();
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
        wh8 wh8Var = this.a;
        if (wh8Var != null) {
            wh8Var.onResume();
        }
        wh8 wh8Var2 = this.b;
        if (wh8Var2 != null) {
            wh8Var2.onResume();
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
                this.c.getSearchField().setCursorColor(vxb.v0(null, vxb.d5, false));
            }
            if (this.fragmentView != null) {
                if (bm.B(vxb.v0(null, vxb.b5, false)) >= 0.721f) {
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
            zf4.g(e, true);
        }
        try {
            wh8 wh8Var = this.a;
            if (wh8Var != null && wh8Var.fragmentView != null) {
                wh8Var.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
        try {
            wh8 wh8Var2 = this.b;
            if (wh8Var2 != null && wh8Var2.fragmentView != null) {
                wh8Var2.onThemeColorsChanged();
            }
        } catch (Exception e3) {
            zf4.g(e3, true);
        }
    }

    public final void p0(boolean z) {
        di8[] di8VarArr;
        int i = 0;
        while (true) {
            di8VarArr = this.n;
            if (i >= di8VarArr.length) {
                break;
            }
            di8VarArr[i].d.H0();
            i++;
        }
        di8VarArr[z ? 1 : 0].d.getAdapter();
        di8VarArr[z ? 1 : 0].d.setPinnedHeaderShadowDrawable(null);
        if (this.actionBar.getTranslationY() != 0.0f) {
            ((lb6) di8VarArr[z ? 1 : 0].d.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
        }
    }
}
