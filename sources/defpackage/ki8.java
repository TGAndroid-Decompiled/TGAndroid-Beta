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
public final class ki8 extends e {
    public static final ui3 E = new ui3((byte) 2);
    public final ci8 a;
    public final ci8 b;
    public t7 c;
    public mx3 d;
    public boolean e;
    public final Paint f;
    public ScrollSlidingTextTabStrip h;
    public final ji8[] n;
    public AnimatorSet r;
    public boolean s;
    public boolean w;
    public boolean x;
    public int y;

    public ki8(HashMap hashMap, ArrayList arrayList, int i, boolean z, gw1 gw1Var) {
        super(null);
        this.e = true;
        this.f = new Paint();
        this.n = new ji8[2];
        this.a = new ci8(0, null, hashMap, arrayList, i, z, gw1Var, false);
        this.b = new ci8(1, null, hashMap, arrayList, i, z, gw1Var, false);
    }

    public static a d0(ki8 ki8Var) {
        return ki8Var.actionBar;
    }

    public static a e0(ki8 ki8Var) {
        return ki8Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        ci8 ci8Var = this.a;
        if (ci8Var != null) {
            ci8Var.addThemeColorKeys(hashSet);
        }
        ci8 ci8Var2 = this.b;
        if (ci8Var2 != null) {
            ci8Var2.addThemeColorKeys(hashSet);
        }
    }

    @Override
    public final View createView(Context context) {
        ji8[] ji8VarArr;
        View view;
        izb.h(gyb.b5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = gyb.d5;
        izb.l(aVar, 5, i, null);
        boolean z = true;
        izb.l(this.actionBar, 1, i, null);
        izb.l(this.actionBar, 3, gyb.C5, null);
        this.actionBar.setBackButtonImage(2131231246);
        ir5 ir5Var = this.parentLayout;
        if (ir5Var != null && ((ActionBarLayout) ir5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f = 44.0f;
        this.actionBar.setExtraHeight(bm.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new qy5(this, (byte) 21));
        this.hasOwnBackground = true;
        t7 a = this.actionBar.x().a(0, 2131232512);
        a.N();
        a.I = new y20(this, (byte) 19);
        this.c = a;
        a.setSearchFieldHint(ki6.M0(2131745401, null));
        EditTextBoldCursor searchField = this.c.getSearchField();
        izb.X(searchField, i, null);
        izb.v(searchField, i, null);
        izb.D(searchField, gyb.Ge, null);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.h = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.h;
        int i2 = gyb.S9;
        int i3 = gyb.T9;
        scrollSlidingTextTabStrip2.M = i2;
        scrollSlidingTextTabStrip2.N = i3;
        scrollSlidingTextTabStrip2.updateColors();
        this.actionBar.addView(this.h, l3f.e(-1, 44, 83));
        this.h.setDelegate(new pd3(this, (byte) 28));
        this.y = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        ii8 ii8Var = new ii8(this, context);
        this.fragmentView = ii8Var;
        ii8Var.setWillNotDraw(false);
        ci8 ci8Var = this.a;
        ci8Var.setParentFragment(this);
        mx3 mx3Var = ci8Var.e0;
        this.d = mx3Var;
        mx3Var.setSizeNotifierLayout(ii8Var);
        for (int i4 = 0; i4 < 4; i4++) {
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        view = ci8Var.d0;
                    } else {
                        view = ci8Var.c0;
                    }
                } else {
                    view = ci8Var.b0;
                }
            } else {
                view = ci8Var.a0;
            }
            ((ViewGroup) view.getParent()).removeView(view);
        }
        FrameLayout frameLayout = ci8Var.a0;
        v86 v86Var = ci8Var.b0;
        wb wbVar = ci8Var.c0;
        View view2 = ci8Var.d0;
        mx3 mx3Var2 = ci8Var.e0;
        ci8 ci8Var2 = this.b;
        ci8Var2.a0 = frameLayout;
        ci8Var2.b0 = v86Var;
        ci8Var2.e0 = mx3Var2;
        ci8Var2.c0 = wbVar;
        ci8Var2.d0 = view2;
        ci8Var2.r0 = false;
        ci8Var2.setParentFragment(this);
        int i5 = 0;
        while (true) {
            ji8VarArr = this.n;
            if (i5 >= ji8VarArr.length) {
                break;
            }
            ji8 ji8Var = new ji8(this, context);
            ji8VarArr[i5] = ji8Var;
            float f2 = f;
            ii8Var.addView(ji8Var, l3f.c(-1.0f, -1));
            if (i5 == 0) {
                ji8 ji8Var2 = ji8VarArr[i5];
                ji8Var2.a = ci8Var;
                ji8Var2.d = ci8Var.L;
            } else if (i5 == 1) {
                ji8 ji8Var3 = ji8VarArr[i5];
                ji8Var3.a = ci8Var2;
                ji8Var3.d = ci8Var2.L;
                ji8Var3.setVisibility(8);
            }
            ji8VarArr[i5].d.setScrollingTouchSlop(1);
            ji8 ji8Var4 = ji8VarArr[i5];
            ji8Var4.b = (FrameLayout) ji8Var4.a.getFragmentView();
            ji8VarArr[i5].d.setClipToPadding(false);
            ji8 ji8Var5 = ji8VarArr[i5];
            ji8Var5.c = ji8Var5.a.getActionBar();
            ji8 ji8Var6 = ji8VarArr[i5];
            ji8Var6.addView(ji8Var6.b, l3f.c(-1.0f, -1));
            ji8 ji8Var7 = ji8VarArr[i5];
            ji8Var7.addView(ji8Var7.c, l3f.c(-2.0f, -1));
            ji8VarArr[i5].c.setVisibility(8);
            ji8VarArr[i5].d.setOnScrollListener(new ok1(this, ji8VarArr[i5].d.getOnScrollListener(), (byte) 6));
            i5++;
            f = f2;
        }
        float f3 = f;
        ii8Var.addView(this.actionBar, l3f.c(-2.0f, -1));
        ii8Var.addView(ci8Var.a0, l3f.e(-1, 48, 83));
        ii8Var.addView(ci8Var.b0, l3f.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        ii8Var.addView(ci8Var.c0, l3f.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip3 = this.h;
        if (scrollSlidingTextTabStrip3 != null) {
            scrollSlidingTextTabStrip3.a(0, ki6.M0(2131748991, null), null);
            this.h.a(1, ki6.M0(2131750419, null), null);
            this.h.setVisibility(0);
            this.actionBar.setExtraHeight(bm.M(f3));
            int currentTabId = this.h.getCurrentTabId();
            if (currentTabId >= 0) {
                ji8VarArr[0].e = currentTabId;
            }
            this.h.c();
        }
        p0(false);
        if (this.h.getCurrentTabId() != this.h.getFirstTabId()) {
            z = false;
        }
        this.e = z;
        if (bm.B(gyb.v0(null, gyb.b5, false)) >= 0.721f) {
            View view3 = this.fragmentView;
            view3.setSystemUiVisibility(view3.getSystemUiVisibility() | 8192);
        }
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new kzb(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.b5));
        arrayList.add(new kzb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Ge));
        arrayList.add(new kzb(this.c.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.d5));
        int i = gyb.S9;
        arrayList.add(new kzb(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.T9));
        arrayList.add(new kzb(this.h.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.C5));
        arrayList.add(new kzb((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.h.getSelectorDrawable()}, (jzb) null, i));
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
            ji8[] ji8VarArr = this.n;
            if (i < ji8VarArr.length) {
                ji8VarArr[i].d.setPinnedSectionOffsetY((int) f);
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
        ci8 ci8Var = this.a;
        if (ci8Var != null) {
            ci8Var.onConfigurationChanged(configuration);
        }
        ci8 ci8Var2 = this.b;
        if (ci8Var2 != null) {
            ci8Var2.onConfigurationChanged(configuration);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        ci8 ci8Var = this.a;
        if (ci8Var != null) {
            ci8Var.onFragmentDestroy();
        }
        ci8 ci8Var2 = this.b;
        if (ci8Var2 != null) {
            ci8Var2.onFragmentDestroy();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        ci8 ci8Var = this.a;
        if (ci8Var != null) {
            ci8Var.onPause();
        }
        ci8 ci8Var2 = this.b;
        if (ci8Var2 != null) {
            ci8Var2.onPause();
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
        ci8 ci8Var = this.a;
        if (ci8Var != null) {
            ci8Var.onResume();
        }
        ci8 ci8Var2 = this.b;
        if (ci8Var2 != null) {
            ci8Var2.onResume();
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
                this.c.getSearchField().setCursorColor(gyb.v0(null, gyb.d5, false));
            }
            if (this.fragmentView != null) {
                if (bm.B(gyb.v0(null, gyb.b5, false)) >= 0.721f) {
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
            cg4.g(e, true);
        }
        try {
            ci8 ci8Var = this.a;
            if (ci8Var != null && ci8Var.fragmentView != null) {
                ci8Var.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
        try {
            ci8 ci8Var2 = this.b;
            if (ci8Var2 != null && ci8Var2.fragmentView != null) {
                ci8Var2.onThemeColorsChanged();
            }
        } catch (Exception e3) {
            cg4.g(e3, true);
        }
    }

    public final void p0(boolean z) {
        ji8[] ji8VarArr;
        int i = 0;
        while (true) {
            ji8VarArr = this.n;
            if (i >= ji8VarArr.length) {
                break;
            }
            ji8VarArr[i].d.H0();
            i++;
        }
        ji8VarArr[z ? 1 : 0].d.getAdapter();
        ji8VarArr[z ? 1 : 0].d.setPinnedHeaderShadowDrawable(null);
        if (this.actionBar.getTranslationY() != 0.0f) {
            ((qb6) ji8VarArr[z ? 1 : 0].d.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
        }
    }
}
