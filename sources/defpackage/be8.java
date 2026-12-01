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
public final class be8 extends e {
    public static final dh3 E = new dh3((byte) 2);
    public final td8 a;
    public final td8 b;
    public r7 c;
    public uv3 d;
    public boolean e;
    public final Paint f;
    public ScrollSlidingTextTabStrip h;
    public final ae8[] n;
    public AnimatorSet r;
    public boolean s;
    public boolean w;
    public boolean x;
    public int y;

    public be8(HashMap hashMap, ArrayList arrayList, int i, boolean z, ov1 ov1Var) {
        super(null);
        this.e = true;
        this.f = new Paint();
        this.n = new ae8[2];
        this.a = new td8(0, null, hashMap, arrayList, i, z, ov1Var, false);
        this.b = new td8(1, null, hashMap, arrayList, i, z, ov1Var, false);
    }

    public static a b0(be8 be8Var) {
        return be8Var.actionBar;
    }

    public static a c0(be8 be8Var) {
        return be8Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        td8 td8Var = this.a;
        if (td8Var != null) {
            td8Var.addThemeColorKeys(hashSet);
        }
        td8 td8Var2 = this.b;
        if (td8Var2 != null) {
            td8Var2.addThemeColorKeys(hashSet);
        }
    }

    @Override
    public final View createView(Context context) {
        ae8[] ae8VarArr;
        View view;
        aub.h(ctb.h5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = ctb.j5;
        aub.l(aVar, 5, i, null);
        boolean z = true;
        aub.l(this.actionBar, 1, i, null);
        aub.l(this.actionBar, 3, ctb.I5, null);
        this.actionBar.setBackButtonImage(2131231246);
        xn5 xn5Var = this.parentLayout;
        if (xn5Var != null && ((ActionBarLayout) xn5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f = 44.0f;
        this.actionBar.setExtraHeight(gl.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new ev5(this, (byte) 21));
        this.hasOwnBackground = true;
        r7 a = this.actionBar.x().a(0, 2131232505);
        a.N();
        a.I = new b20(this, (byte) 18);
        this.c = a;
        a.setSearchFieldHint(ve6.M0(2131745481, null));
        EditTextBoldCursor searchField = this.c.getSearchField();
        aub.X(searchField, i, null);
        aub.v(searchField, i, null);
        aub.D(searchField, ctb.Me, null);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.h = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.h;
        int i2 = ctb.Y9;
        int i3 = ctb.Z9;
        scrollSlidingTextTabStrip2.M = i2;
        scrollSlidingTextTabStrip2.N = i3;
        scrollSlidingTextTabStrip2.updateColors();
        this.actionBar.addView(this.h, uxe.e(-1, 44, 83));
        this.h.setDelegate(new fo3(this, (byte) 25));
        this.y = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        zd8 zd8Var = new zd8(this, context);
        this.fragmentView = zd8Var;
        zd8Var.setWillNotDraw(false);
        td8 td8Var = this.a;
        td8Var.setParentFragment(this);
        uv3 uv3Var = td8Var.e0;
        this.d = uv3Var;
        uv3Var.setSizeNotifierLayout(zd8Var);
        for (int i4 = 0; i4 < 4; i4++) {
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        view = td8Var.d0;
                    } else {
                        view = td8Var.c0;
                    }
                } else {
                    view = td8Var.b0;
                }
            } else {
                view = td8Var.a0;
            }
            ((ViewGroup) view.getParent()).removeView(view);
        }
        FrameLayout frameLayout = td8Var.a0;
        g56 g56Var = td8Var.b0;
        sb sbVar = td8Var.c0;
        View view2 = td8Var.d0;
        uv3 uv3Var2 = td8Var.e0;
        td8 td8Var2 = this.b;
        td8Var2.a0 = frameLayout;
        td8Var2.b0 = g56Var;
        td8Var2.e0 = uv3Var2;
        td8Var2.c0 = sbVar;
        td8Var2.d0 = view2;
        td8Var2.r0 = false;
        td8Var2.setParentFragment(this);
        int i5 = 0;
        while (true) {
            ae8VarArr = this.n;
            if (i5 >= ae8VarArr.length) {
                break;
            }
            ae8 ae8Var = new ae8(this, context);
            ae8VarArr[i5] = ae8Var;
            float f2 = f;
            zd8Var.addView(ae8Var, uxe.c(-1.0f, -1));
            if (i5 == 0) {
                ae8 ae8Var2 = ae8VarArr[i5];
                ae8Var2.a = td8Var;
                ae8Var2.d = td8Var.L;
            } else if (i5 == 1) {
                ae8 ae8Var3 = ae8VarArr[i5];
                ae8Var3.a = td8Var2;
                ae8Var3.d = td8Var2.L;
                ae8Var3.setVisibility(8);
            }
            ae8VarArr[i5].d.setScrollingTouchSlop(1);
            ae8 ae8Var4 = ae8VarArr[i5];
            ae8Var4.b = (FrameLayout) ae8Var4.a.getFragmentView();
            ae8VarArr[i5].d.setClipToPadding(false);
            ae8 ae8Var5 = ae8VarArr[i5];
            ae8Var5.c = ae8Var5.a.getActionBar();
            ae8 ae8Var6 = ae8VarArr[i5];
            ae8Var6.addView(ae8Var6.b, uxe.c(-1.0f, -1));
            ae8 ae8Var7 = ae8VarArr[i5];
            ae8Var7.addView(ae8Var7.c, uxe.c(-2.0f, -1));
            ae8VarArr[i5].c.setVisibility(8);
            ae8VarArr[i5].d.setOnScrollListener(new pj1(this, ae8VarArr[i5].d.getOnScrollListener(), (byte) 6));
            i5++;
            f = f2;
        }
        float f3 = f;
        zd8Var.addView(this.actionBar, uxe.c(-2.0f, -1));
        zd8Var.addView(td8Var.a0, uxe.e(-1, 48, 83));
        zd8Var.addView(td8Var.b0, uxe.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        zd8Var.addView(td8Var.c0, uxe.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip3 = this.h;
        if (scrollSlidingTextTabStrip3 != null) {
            scrollSlidingTextTabStrip3.a(0, ve6.M0(2131749016, null), null);
            this.h.a(1, ve6.M0(2131750421, null), null);
            this.h.setVisibility(0);
            this.actionBar.setExtraHeight(gl.M(f3));
            int currentTabId = this.h.getCurrentTabId();
            if (currentTabId >= 0) {
                ae8VarArr[0].e = currentTabId;
            }
            this.h.c();
        }
        n0(false);
        if (this.h.getCurrentTabId() != this.h.getFirstTabId()) {
            z = false;
        }
        this.e = z;
        if (gl.B(ctb.w0(null, ctb.h5, false)) >= 0.721f) {
            View view3 = this.fragmentView;
            view3.setSystemUiVisibility(view3.getSystemUiVisibility() | 8192);
        }
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cub(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.h5));
        arrayList.add(new cub(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.Me));
        arrayList.add(new cub(this.c.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.j5));
        int i = ctb.Y9;
        arrayList.add(new cub(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.Z9));
        arrayList.add(new cub(this.h.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.I5));
        arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.h.getSelectorDrawable()}, (bub) null, i));
        arrayList.addAll(this.a.getThemeDescriptions());
        arrayList.addAll(this.b.getThemeDescriptions());
        return arrayList;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return this.e;
    }

    public final void l0(String str) {
        this.c.getSearchField().setText(str);
        this.c.getSearchField().setSelection(str.length());
        this.actionBar.H();
    }

    public final void m0(float f) {
        this.actionBar.setTranslationY(f);
        int i = 0;
        while (true) {
            ae8[] ae8VarArr = this.n;
            if (i < ae8VarArr.length) {
                ae8VarArr[i].d.setPinnedSectionOffsetY((int) f);
                i++;
            } else {
                this.fragmentView.invalidate();
                return;
            }
        }
    }

    public final void n0(boolean z) {
        ae8[] ae8VarArr;
        int i = 0;
        while (true) {
            ae8VarArr = this.n;
            if (i >= ae8VarArr.length) {
                break;
            }
            ae8VarArr[i].d.G0();
            i++;
        }
        ae8VarArr[z ? 1 : 0].d.getAdapter();
        ae8VarArr[z ? 1 : 0].d.setPinnedHeaderShadowDrawable(null);
        if (this.actionBar.getTranslationY() != 0.0f) {
            ((b86) ae8VarArr[z ? 1 : 0].d.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        td8 td8Var = this.a;
        if (td8Var != null) {
            td8Var.onConfigurationChanged(configuration);
        }
        td8 td8Var2 = this.b;
        if (td8Var2 != null) {
            td8Var2.onConfigurationChanged(configuration);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        td8 td8Var = this.a;
        if (td8Var != null) {
            td8Var.onFragmentDestroy();
        }
        td8 td8Var2 = this.b;
        if (td8Var2 != null) {
            td8Var2.onFragmentDestroy();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        td8 td8Var = this.a;
        if (td8Var != null) {
            td8Var.onPause();
        }
        td8 td8Var2 = this.b;
        if (td8Var2 != null) {
            td8Var2.onPause();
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
        td8 td8Var = this.a;
        if (td8Var != null) {
            td8Var.onResume();
        }
        td8 td8Var2 = this.b;
        if (td8Var2 != null) {
            td8Var2.onResume();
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
                this.c.getSearchField().setCursorColor(ctb.w0(null, ctb.j5, false));
            }
            if (this.fragmentView != null) {
                if (gl.B(ctb.w0(null, ctb.h5, false)) >= 0.721f) {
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
            ae4.g(e, true);
        }
        try {
            td8 td8Var = this.a;
            if (td8Var != null && td8Var.fragmentView != null) {
                td8Var.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            ae4.g(e2, true);
        }
        try {
            td8 td8Var2 = this.b;
            if (td8Var2 != null && td8Var2.fragmentView != null) {
                td8Var2.onThemeColorsChanged();
            }
        } catch (Exception e3) {
            ae4.g(e3, true);
        }
    }
}
