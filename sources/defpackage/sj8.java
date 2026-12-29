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
public final class sj8 extends e {
    public static final ij3 H = new ij3((byte) 2);
    public final kj8 a;
    public final kj8 b;
    public r7 c;
    public ay3 d;
    public boolean e;
    public final Paint f;
    public ScrollSlidingTextTabStrip h;
    public final rj8[] n;
    public AnimatorSet r;
    public boolean s;
    public boolean w;
    public boolean x;
    public int y;

    public sj8(HashMap hashMap, ArrayList arrayList, int i, boolean z, yv1 yv1Var) {
        super(null);
        this.e = true;
        this.f = new Paint();
        this.n = new rj8[2];
        this.a = new kj8(0, null, hashMap, arrayList, i, z, yv1Var, false);
        this.b = new kj8(1, null, hashMap, arrayList, i, z, yv1Var, false);
    }

    public static a k0(sj8 sj8Var) {
        return sj8Var.actionBar;
    }

    public static a l0(sj8 sj8Var) {
        return sj8Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        kj8 kj8Var = this.a;
        if (kj8Var != null) {
            kj8Var.addThemeColorKeys(hashSet);
        }
        kj8 kj8Var2 = this.b;
        if (kj8Var2 != null) {
            kj8Var2.addThemeColorKeys(hashSet);
        }
    }

    @Override
    public final View createView(Context context) {
        rj8[] rj8VarArr;
        View view;
        ane.h(yle.b5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = yle.d5;
        ane.l(aVar, 5, i, null);
        boolean z = true;
        ane.l(this.actionBar, 1, i, null);
        ane.l(this.actionBar, 3, yle.C5, null);
        this.actionBar.setBackButtonImage(2131231249);
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null && ((ActionBarLayout) lr5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f = 44.0f;
        this.actionBar.setExtraHeight(nm.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new gz5(this, (byte) 24));
        this.hasOwnBackground = true;
        r7 a = this.actionBar.y().a(0, 2131232517);
        a.O();
        a.L = new s30(this, (byte) 19);
        this.c = a;
        a.setSearchFieldHint(fj6.M0(2131745290, null));
        EditTextBoldCursor searchField = this.c.getSearchField();
        ane.X(searchField, i, null);
        ane.v(searchField, i, null);
        ane.D(searchField, yle.Ge, null);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.h = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.h;
        int i2 = yle.S9;
        int i3 = yle.T9;
        scrollSlidingTextTabStrip2.P = i2;
        scrollSlidingTextTabStrip2.Q = i3;
        scrollSlidingTextTabStrip2.updateColors();
        this.actionBar.addView(this.h, euh.e(-1, 44, 83));
        this.h.setDelegate(new v87(this, (byte) 9));
        this.y = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        qj8 qj8Var = new qj8(this, context);
        this.fragmentView = qj8Var;
        qj8Var.setWillNotDraw(false);
        kj8 kj8Var = this.a;
        kj8Var.setParentFragment(this);
        ay3 ay3Var = kj8Var.h0;
        this.d = ay3Var;
        ay3Var.setSizeNotifierLayout(qj8Var);
        for (int i4 = 0; i4 < 4; i4++) {
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        view = kj8Var.g0;
                    } else {
                        view = kj8Var.f0;
                    }
                } else {
                    view = kj8Var.e0;
                }
            } else {
                view = kj8Var.d0;
            }
            ((ViewGroup) view.getParent()).removeView(view);
        }
        FrameLayout frameLayout = kj8Var.d0;
        tx5 tx5Var = kj8Var.e0;
        ub ubVar = kj8Var.f0;
        View view2 = kj8Var.g0;
        ay3 ay3Var2 = kj8Var.h0;
        kj8 kj8Var2 = this.b;
        kj8Var2.d0 = frameLayout;
        kj8Var2.e0 = tx5Var;
        kj8Var2.h0 = ay3Var2;
        kj8Var2.f0 = ubVar;
        kj8Var2.g0 = view2;
        kj8Var2.u0 = false;
        kj8Var2.setParentFragment(this);
        int i5 = 0;
        while (true) {
            rj8VarArr = this.n;
            if (i5 >= rj8VarArr.length) {
                break;
            }
            rj8 rj8Var = new rj8(this, context);
            rj8VarArr[i5] = rj8Var;
            float f2 = f;
            qj8Var.addView(rj8Var, euh.c(-1.0f, -1));
            if (i5 == 0) {
                rj8 rj8Var2 = rj8VarArr[i5];
                rj8Var2.a = kj8Var;
                rj8Var2.d = kj8Var.O;
            } else if (i5 == 1) {
                rj8 rj8Var3 = rj8VarArr[i5];
                rj8Var3.a = kj8Var2;
                rj8Var3.d = kj8Var2.O;
                rj8Var3.setVisibility(8);
            }
            rj8VarArr[i5].d.setScrollingTouchSlop(1);
            rj8 rj8Var4 = rj8VarArr[i5];
            rj8Var4.b = (FrameLayout) rj8Var4.a.getFragmentView();
            rj8VarArr[i5].d.setClipToPadding(false);
            rj8 rj8Var5 = rj8VarArr[i5];
            rj8Var5.c = rj8Var5.a.getActionBar();
            rj8 rj8Var6 = rj8VarArr[i5];
            rj8Var6.addView(rj8Var6.b, euh.c(-1.0f, -1));
            rj8 rj8Var7 = rj8VarArr[i5];
            rj8Var7.addView(rj8Var7.c, euh.c(-2.0f, -1));
            rj8VarArr[i5].c.setVisibility(8);
            rj8VarArr[i5].d.setOnScrollListener(new sk1(this, rj8VarArr[i5].d.getOnScrollListener(), (byte) 7));
            i5++;
            f = f2;
        }
        float f3 = f;
        qj8Var.addView(this.actionBar, euh.c(-2.0f, -1));
        qj8Var.addView(kj8Var.d0, euh.e(-1, 48, 83));
        qj8Var.addView(kj8Var.e0, euh.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        qj8Var.addView(kj8Var.f0, euh.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip3 = this.h;
        if (scrollSlidingTextTabStrip3 != null) {
            scrollSlidingTextTabStrip3.a(0, fj6.M0(2131748912, null), null);
            this.h.a(1, fj6.M0(2131750348, null), null);
            this.h.setVisibility(0);
            this.actionBar.setExtraHeight(nm.M(f3));
            int currentTabId = this.h.getCurrentTabId();
            if (currentTabId >= 0) {
                rj8VarArr[0].e = currentTabId;
            }
            this.h.c();
        }
        w0(false);
        if (this.h.getCurrentTabId() != this.h.getFirstTabId()) {
            z = false;
        }
        this.e = z;
        if (nm.B(yle.v0(null, yle.b5, false)) >= 0.721f) {
            View view3 = this.fragmentView;
            view3.setSystemUiVisibility(view3.getSystemUiVisibility() | 8192);
        }
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.b5));
        arrayList.add(new cne(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Ge));
        arrayList.add(new cne(this.c.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.d5));
        int i = yle.S9;
        arrayList.add(new cne(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.T9));
        arrayList.add(new cne(this.h.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.C5));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.h.getSelectorDrawable()}, (bne) null, i));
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
        kj8 kj8Var = this.a;
        if (kj8Var != null) {
            kj8Var.onConfigurationChanged(configuration);
        }
        kj8 kj8Var2 = this.b;
        if (kj8Var2 != null) {
            kj8Var2.onConfigurationChanged(configuration);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        kj8 kj8Var = this.a;
        if (kj8Var != null) {
            kj8Var.onFragmentDestroy();
        }
        kj8 kj8Var2 = this.b;
        if (kj8Var2 != null) {
            kj8Var2.onFragmentDestroy();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        kj8 kj8Var = this.a;
        if (kj8Var != null) {
            kj8Var.onPause();
        }
        kj8 kj8Var2 = this.b;
        if (kj8Var2 != null) {
            kj8Var2.onPause();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        r7 r7Var = this.c;
        if (r7Var != null) {
            r7Var.H(true);
            getParentActivity().getWindow().setSoftInputMode(32);
        }
        kj8 kj8Var = this.a;
        if (kj8Var != null) {
            kj8Var.onResume();
        }
        kj8 kj8Var2 = this.b;
        if (kj8Var2 != null) {
            kj8Var2.onResume();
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
                this.c.getSearchField().setCursorColor(yle.v0(null, yle.d5, false));
            }
            if (this.fragmentView != null) {
                if (nm.B(yle.v0(null, yle.b5, false)) >= 0.721f) {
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
            ug4.g(e, true);
        }
        try {
            kj8 kj8Var = this.a;
            if (kj8Var != null && kj8Var.fragmentView != null) {
                kj8Var.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
        try {
            kj8 kj8Var2 = this.b;
            if (kj8Var2 != null && kj8Var2.fragmentView != null) {
                kj8Var2.onThemeColorsChanged();
            }
        } catch (Exception e3) {
            ug4.g(e3, true);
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
            rj8[] rj8VarArr = this.n;
            if (i < rj8VarArr.length) {
                rj8VarArr[i].d.setPinnedSectionOffsetY((int) f);
                i++;
            } else {
                this.fragmentView.invalidate();
                return;
            }
        }
    }

    public final void w0(boolean z) {
        rj8[] rj8VarArr;
        int i = 0;
        while (true) {
            rj8VarArr = this.n;
            if (i >= rj8VarArr.length) {
                break;
            }
            rj8VarArr[i].d.I0();
            i++;
        }
        rj8VarArr[z ? 1 : 0].d.getAdapter();
        rj8VarArr[z ? 1 : 0].d.setPinnedHeaderShadowDrawable(null);
        if (this.actionBar.getTranslationY() != 0.0f) {
            ((xb6) rj8VarArr[z ? 1 : 0].d.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
        }
    }
}
