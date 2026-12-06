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
public final class hg8 extends e {
    public static final ci3 E = new ci3((byte) 2);
    public final zf8 a;
    public final zf8 b;
    public t7 c;
    public tw3 d;
    public boolean e;
    public final Paint f;
    public ScrollSlidingTextTabStrip h;
    public final gg8[] n;
    public AnimatorSet r;
    public boolean s;
    public boolean w;
    public boolean x;
    public int y;

    public hg8(HashMap hashMap, ArrayList arrayList, int i, boolean z, gw1 gw1Var) {
        super(null);
        this.e = true;
        this.f = new Paint();
        this.n = new gg8[2];
        this.a = new zf8(0, null, hashMap, arrayList, i, z, gw1Var, false);
        this.b = new zf8(1, null, hashMap, arrayList, i, z, gw1Var, false);
    }

    public static a c0(hg8 hg8Var) {
        return hg8Var.actionBar;
    }

    public static a d0(hg8 hg8Var) {
        return hg8Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        zf8 zf8Var = this.a;
        if (zf8Var != null) {
            zf8Var.addThemeColorKeys(hashSet);
        }
        zf8 zf8Var2 = this.b;
        if (zf8Var2 != null) {
            zf8Var2.addThemeColorKeys(hashSet);
        }
    }

    @Override
    public final View createView(Context context) {
        gg8[] gg8VarArr;
        View view;
        qwb.h(svb.h5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = svb.j5;
        qwb.l(aVar, 5, i, null);
        boolean z = true;
        qwb.l(this.actionBar, 1, i, null);
        qwb.l(this.actionBar, 3, svb.I5, null);
        this.actionBar.setBackButtonImage(2131231246);
        fp5 fp5Var = this.parentLayout;
        if (fp5Var != null && ((ActionBarLayout) fp5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f = 44.0f;
        this.actionBar.setExtraHeight(ul.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new mw5(this, (byte) 21));
        this.hasOwnBackground = true;
        t7 a = this.actionBar.x().a(0, 2131232510);
        a.N();
        a.I = new u20(this, (byte) 19);
        this.c = a;
        a.setSearchFieldHint(fg6.M0(2131745434, null));
        EditTextBoldCursor searchField = this.c.getSearchField();
        qwb.X(searchField, i, null);
        qwb.v(searchField, i, null);
        qwb.D(searchField, svb.Me, null);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.h = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.h;
        int i2 = svb.Y9;
        int i3 = svb.Z9;
        scrollSlidingTextTabStrip2.M = i2;
        scrollSlidingTextTabStrip2.N = i3;
        scrollSlidingTextTabStrip2.updateColors();
        this.actionBar.addView(this.h, n0f.e(-1, 44, 83));
        this.h.setDelegate(new ad3(this, (byte) 29));
        this.y = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        fg8 fg8Var = new fg8(this, context);
        this.fragmentView = fg8Var;
        fg8Var.setWillNotDraw(false);
        zf8 zf8Var = this.a;
        zf8Var.setParentFragment(this);
        tw3 tw3Var = zf8Var.e0;
        this.d = tw3Var;
        tw3Var.setSizeNotifierLayout(fg8Var);
        for (int i4 = 0; i4 < 4; i4++) {
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        view = zf8Var.d0;
                    } else {
                        view = zf8Var.c0;
                    }
                } else {
                    view = zf8Var.b0;
                }
            } else {
                view = zf8Var.a0;
            }
            ((ViewGroup) view.getParent()).removeView(view);
        }
        FrameLayout frameLayout = zf8Var.a0;
        p66 p66Var = zf8Var.b0;
        vb vbVar = zf8Var.c0;
        View view2 = zf8Var.d0;
        tw3 tw3Var2 = zf8Var.e0;
        zf8 zf8Var2 = this.b;
        zf8Var2.a0 = frameLayout;
        zf8Var2.b0 = p66Var;
        zf8Var2.e0 = tw3Var2;
        zf8Var2.c0 = vbVar;
        zf8Var2.d0 = view2;
        zf8Var2.r0 = false;
        zf8Var2.setParentFragment(this);
        int i5 = 0;
        while (true) {
            gg8VarArr = this.n;
            if (i5 >= gg8VarArr.length) {
                break;
            }
            gg8 gg8Var = new gg8(this, context);
            gg8VarArr[i5] = gg8Var;
            float f2 = f;
            fg8Var.addView(gg8Var, n0f.c(-1.0f, -1));
            if (i5 == 0) {
                gg8 gg8Var2 = gg8VarArr[i5];
                gg8Var2.a = zf8Var;
                gg8Var2.d = zf8Var.L;
            } else if (i5 == 1) {
                gg8 gg8Var3 = gg8VarArr[i5];
                gg8Var3.a = zf8Var2;
                gg8Var3.d = zf8Var2.L;
                gg8Var3.setVisibility(8);
            }
            gg8VarArr[i5].d.setScrollingTouchSlop(1);
            gg8 gg8Var4 = gg8VarArr[i5];
            gg8Var4.b = (FrameLayout) gg8Var4.a.getFragmentView();
            gg8VarArr[i5].d.setClipToPadding(false);
            gg8 gg8Var5 = gg8VarArr[i5];
            gg8Var5.c = gg8Var5.a.getActionBar();
            gg8 gg8Var6 = gg8VarArr[i5];
            gg8Var6.addView(gg8Var6.b, n0f.c(-1.0f, -1));
            gg8 gg8Var7 = gg8VarArr[i5];
            gg8Var7.addView(gg8Var7.c, n0f.c(-2.0f, -1));
            gg8VarArr[i5].c.setVisibility(8);
            gg8VarArr[i5].d.setOnScrollListener(new ik1(this, gg8VarArr[i5].d.getOnScrollListener(), (byte) 6));
            i5++;
            f = f2;
        }
        float f3 = f;
        fg8Var.addView(this.actionBar, n0f.c(-2.0f, -1));
        fg8Var.addView(zf8Var.a0, n0f.e(-1, 48, 83));
        fg8Var.addView(zf8Var.b0, n0f.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        fg8Var.addView(zf8Var.c0, n0f.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip3 = this.h;
        if (scrollSlidingTextTabStrip3 != null) {
            scrollSlidingTextTabStrip3.a(0, fg6.M0(2131749017, null), null);
            this.h.a(1, fg6.M0(2131750422, null), null);
            this.h.setVisibility(0);
            this.actionBar.setExtraHeight(ul.M(f3));
            int currentTabId = this.h.getCurrentTabId();
            if (currentTabId >= 0) {
                gg8VarArr[0].e = currentTabId;
            }
            this.h.c();
        }
        o0(false);
        if (this.h.getCurrentTabId() != this.h.getFirstTabId()) {
            z = false;
        }
        this.e = z;
        if (ul.B(svb.x0(null, svb.h5, false)) >= 0.721f) {
            View view3 = this.fragmentView;
            view3.setSystemUiVisibility(view3.getSystemUiVisibility() | 8192);
        }
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.h5));
        arrayList.add(new swb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Me));
        arrayList.add(new swb(this.c.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.j5));
        int i = svb.Y9;
        arrayList.add(new swb(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Z9));
        arrayList.add(new swb(this.h.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.I5));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.h.getSelectorDrawable()}, (rwb) null, i));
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
        this.actionBar.G();
    }

    public final void n0(float f) {
        this.actionBar.setTranslationY(f);
        int i = 0;
        while (true) {
            gg8[] gg8VarArr = this.n;
            if (i < gg8VarArr.length) {
                gg8VarArr[i].d.setPinnedSectionOffsetY((int) f);
                i++;
            } else {
                this.fragmentView.invalidate();
                return;
            }
        }
    }

    public final void o0(boolean z) {
        gg8[] gg8VarArr;
        int i = 0;
        while (true) {
            gg8VarArr = this.n;
            if (i >= gg8VarArr.length) {
                break;
            }
            gg8VarArr[i].d.G0();
            i++;
        }
        gg8VarArr[z ? 1 : 0].d.getAdapter();
        gg8VarArr[z ? 1 : 0].d.setPinnedHeaderShadowDrawable(null);
        if (this.actionBar.getTranslationY() != 0.0f) {
            ((l96) gg8VarArr[z ? 1 : 0].d.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        zf8 zf8Var = this.a;
        if (zf8Var != null) {
            zf8Var.onConfigurationChanged(configuration);
        }
        zf8 zf8Var2 = this.b;
        if (zf8Var2 != null) {
            zf8Var2.onConfigurationChanged(configuration);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        zf8 zf8Var = this.a;
        if (zf8Var != null) {
            zf8Var.onFragmentDestroy();
        }
        zf8 zf8Var2 = this.b;
        if (zf8Var2 != null) {
            zf8Var2.onFragmentDestroy();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        zf8 zf8Var = this.a;
        if (zf8Var != null) {
            zf8Var.onPause();
        }
        zf8 zf8Var2 = this.b;
        if (zf8Var2 != null) {
            zf8Var2.onPause();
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
        zf8 zf8Var = this.a;
        if (zf8Var != null) {
            zf8Var.onResume();
        }
        zf8 zf8Var2 = this.b;
        if (zf8Var2 != null) {
            zf8Var2.onResume();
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
                this.c.getSearchField().setCursorColor(svb.x0(null, svb.j5, false));
            }
            if (this.fragmentView != null) {
                if (ul.B(svb.x0(null, svb.h5, false)) >= 0.721f) {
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
            if4.g(e, true);
        }
        try {
            zf8 zf8Var = this.a;
            if (zf8Var != null && zf8Var.fragmentView != null) {
                zf8Var.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            if4.g(e2, true);
        }
        try {
            zf8 zf8Var2 = this.b;
            if (zf8Var2 != null && zf8Var2.fragmentView != null) {
                zf8Var2.onThemeColorsChanged();
            }
        } catch (Exception e3) {
            if4.g(e3, true);
        }
    }
}
