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
public final class ce8 extends e {
    public static final dh3 E = new dh3((byte) 2);
    public final ud8 a;
    public final ud8 b;
    public r7 c;
    public tv3 d;
    public boolean e;
    public final Paint f;
    public ScrollSlidingTextTabStrip h;
    public final be8[] n;
    public AnimatorSet r;
    public boolean s;
    public boolean w;
    public boolean x;
    public int y;

    public ce8(HashMap hashMap, ArrayList arrayList, int i, boolean z, ov1 ov1Var) {
        super(null);
        this.e = true;
        this.f = new Paint();
        this.n = new be8[2];
        this.a = new ud8(0, null, hashMap, arrayList, i, z, ov1Var, false);
        this.b = new ud8(1, null, hashMap, arrayList, i, z, ov1Var, false);
    }

    public static a c0(ce8 ce8Var) {
        return ce8Var.actionBar;
    }

    public static a d0(ce8 ce8Var) {
        return ce8Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        ud8 ud8Var = this.a;
        if (ud8Var != null) {
            ud8Var.addThemeColorKeys(hashSet);
        }
        ud8 ud8Var2 = this.b;
        if (ud8Var2 != null) {
            ud8Var2.addThemeColorKeys(hashSet);
        }
    }

    @Override
    public final View createView(Context context) {
        be8[] be8VarArr;
        View view;
        cub.h(etb.h5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = etb.j5;
        cub.l(aVar, 5, i, null);
        boolean z = true;
        cub.l(this.actionBar, 1, i, null);
        cub.l(this.actionBar, 3, etb.I5, null);
        this.actionBar.setBackButtonImage(2131231246);
        wn5 wn5Var = this.parentLayout;
        if (wn5Var != null && ((ActionBarLayout) wn5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f = 44.0f;
        this.actionBar.setExtraHeight(gl.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new dv5(this, (byte) 21));
        this.hasOwnBackground = true;
        r7 a = this.actionBar.x().a(0, 2131232506);
        a.N();
        a.I = new b20(this, (byte) 18);
        this.c = a;
        a.setSearchFieldHint(ue6.M0(2131745476, null));
        EditTextBoldCursor searchField = this.c.getSearchField();
        cub.X(searchField, i, null);
        cub.v(searchField, i, null);
        cub.D(searchField, etb.Me, null);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.h = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.h;
        int i2 = etb.Y9;
        int i3 = etb.Z9;
        scrollSlidingTextTabStrip2.M = i2;
        scrollSlidingTextTabStrip2.N = i3;
        scrollSlidingTextTabStrip2.updateColors();
        this.actionBar.addView(this.h, vxe.e(-1, 44, 83));
        this.h.setDelegate(new eo3(this, (byte) 25));
        this.y = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        ae8 ae8Var = new ae8(this, context);
        this.fragmentView = ae8Var;
        ae8Var.setWillNotDraw(false);
        ud8 ud8Var = this.a;
        ud8Var.setParentFragment(this);
        tv3 tv3Var = ud8Var.e0;
        this.d = tv3Var;
        tv3Var.setSizeNotifierLayout(ae8Var);
        for (int i4 = 0; i4 < 4; i4++) {
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        view = ud8Var.d0;
                    } else {
                        view = ud8Var.c0;
                    }
                } else {
                    view = ud8Var.b0;
                }
            } else {
                view = ud8Var.a0;
            }
            ((ViewGroup) view.getParent()).removeView(view);
        }
        FrameLayout frameLayout = ud8Var.a0;
        f56 f56Var = ud8Var.b0;
        sb sbVar = ud8Var.c0;
        View view2 = ud8Var.d0;
        tv3 tv3Var2 = ud8Var.e0;
        ud8 ud8Var2 = this.b;
        ud8Var2.a0 = frameLayout;
        ud8Var2.b0 = f56Var;
        ud8Var2.e0 = tv3Var2;
        ud8Var2.c0 = sbVar;
        ud8Var2.d0 = view2;
        ud8Var2.r0 = false;
        ud8Var2.setParentFragment(this);
        int i5 = 0;
        while (true) {
            be8VarArr = this.n;
            if (i5 >= be8VarArr.length) {
                break;
            }
            be8 be8Var = new be8(this, context);
            be8VarArr[i5] = be8Var;
            float f2 = f;
            ae8Var.addView(be8Var, vxe.c(-1.0f, -1));
            if (i5 == 0) {
                be8 be8Var2 = be8VarArr[i5];
                be8Var2.a = ud8Var;
                be8Var2.d = ud8Var.L;
            } else if (i5 == 1) {
                be8 be8Var3 = be8VarArr[i5];
                be8Var3.a = ud8Var2;
                be8Var3.d = ud8Var2.L;
                be8Var3.setVisibility(8);
            }
            be8VarArr[i5].d.setScrollingTouchSlop(1);
            be8 be8Var4 = be8VarArr[i5];
            be8Var4.b = (FrameLayout) be8Var4.a.getFragmentView();
            be8VarArr[i5].d.setClipToPadding(false);
            be8 be8Var5 = be8VarArr[i5];
            be8Var5.c = be8Var5.a.getActionBar();
            be8 be8Var6 = be8VarArr[i5];
            be8Var6.addView(be8Var6.b, vxe.c(-1.0f, -1));
            be8 be8Var7 = be8VarArr[i5];
            be8Var7.addView(be8Var7.c, vxe.c(-2.0f, -1));
            be8VarArr[i5].c.setVisibility(8);
            be8VarArr[i5].d.setOnScrollListener(new pj1(this, be8VarArr[i5].d.getOnScrollListener(), (byte) 6));
            i5++;
            f = f2;
        }
        float f3 = f;
        ae8Var.addView(this.actionBar, vxe.c(-2.0f, -1));
        ae8Var.addView(ud8Var.a0, vxe.e(-1, 48, 83));
        ae8Var.addView(ud8Var.b0, vxe.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        ae8Var.addView(ud8Var.c0, vxe.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip3 = this.h;
        if (scrollSlidingTextTabStrip3 != null) {
            scrollSlidingTextTabStrip3.a(0, ue6.M0(2131749016, null), null);
            this.h.a(1, ue6.M0(2131750421, null), null);
            this.h.setVisibility(0);
            this.actionBar.setExtraHeight(gl.M(f3));
            int currentTabId = this.h.getCurrentTabId();
            if (currentTabId >= 0) {
                be8VarArr[0].e = currentTabId;
            }
            this.h.c();
        }
        o0(false);
        if (this.h.getCurrentTabId() != this.h.getFirstTabId()) {
            z = false;
        }
        this.e = z;
        if (gl.B(etb.w0(null, etb.h5, false)) >= 0.721f) {
            View view3 = this.fragmentView;
            view3.setSystemUiVisibility(view3.getSystemUiVisibility() | 8192);
        }
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eub(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.h5));
        arrayList.add(new eub(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Me));
        arrayList.add(new eub(this.c.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.j5));
        int i = etb.Y9;
        arrayList.add(new eub(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Z9));
        arrayList.add(new eub(this.h.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.I5));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.h.getSelectorDrawable()}, (dub) null, i));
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
            be8[] be8VarArr = this.n;
            if (i < be8VarArr.length) {
                be8VarArr[i].d.setPinnedSectionOffsetY((int) f);
                i++;
            } else {
                this.fragmentView.invalidate();
                return;
            }
        }
    }

    public final void o0(boolean z) {
        be8[] be8VarArr;
        int i = 0;
        while (true) {
            be8VarArr = this.n;
            if (i >= be8VarArr.length) {
                break;
            }
            be8VarArr[i].d.G0();
            i++;
        }
        be8VarArr[z ? 1 : 0].d.getAdapter();
        be8VarArr[z ? 1 : 0].d.setPinnedHeaderShadowDrawable(null);
        if (this.actionBar.getTranslationY() != 0.0f) {
            ((a86) be8VarArr[z ? 1 : 0].d.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ud8 ud8Var = this.a;
        if (ud8Var != null) {
            ud8Var.onConfigurationChanged(configuration);
        }
        ud8 ud8Var2 = this.b;
        if (ud8Var2 != null) {
            ud8Var2.onConfigurationChanged(configuration);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        ud8 ud8Var = this.a;
        if (ud8Var != null) {
            ud8Var.onFragmentDestroy();
        }
        ud8 ud8Var2 = this.b;
        if (ud8Var2 != null) {
            ud8Var2.onFragmentDestroy();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        ud8 ud8Var = this.a;
        if (ud8Var != null) {
            ud8Var.onPause();
        }
        ud8 ud8Var2 = this.b;
        if (ud8Var2 != null) {
            ud8Var2.onPause();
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
        ud8 ud8Var = this.a;
        if (ud8Var != null) {
            ud8Var.onResume();
        }
        ud8 ud8Var2 = this.b;
        if (ud8Var2 != null) {
            ud8Var2.onResume();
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
                this.c.getSearchField().setCursorColor(etb.w0(null, etb.j5, false));
            }
            if (this.fragmentView != null) {
                if (gl.B(etb.w0(null, etb.h5, false)) >= 0.721f) {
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
            zd4.g(e, true);
        }
        try {
            ud8 ud8Var = this.a;
            if (ud8Var != null && ud8Var.fragmentView != null) {
                ud8Var.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            zd4.g(e2, true);
        }
        try {
            ud8 ud8Var2 = this.b;
            if (ud8Var2 != null && ud8Var2.fragmentView != null) {
                ud8Var2.onThemeColorsChanged();
            }
        } catch (Exception e3) {
            zd4.g(e3, true);
        }
    }
}
