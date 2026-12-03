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
public final class se8 extends e {
    public static final xh3 E = new xh3((byte) 2);
    public final ke8 a;
    public final ke8 b;
    public r7 c;
    public ow3 d;
    public boolean e;
    public final Paint f;
    public ScrollSlidingTextTabStrip h;
    public final re8[] n;
    public AnimatorSet r;
    public boolean s;
    public boolean w;
    public boolean x;
    public int y;

    public se8(HashMap hashMap, ArrayList arrayList, int i, boolean z, cw1 cw1Var) {
        super(null);
        this.e = true;
        this.f = new Paint();
        this.n = new re8[2];
        this.a = new ke8(0, null, hashMap, arrayList, i, z, cw1Var, false);
        this.b = new ke8(1, null, hashMap, arrayList, i, z, cw1Var, false);
    }

    public static a c0(se8 se8Var) {
        return se8Var.actionBar;
    }

    public static a d0(se8 se8Var) {
        return se8Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        ke8 ke8Var = this.a;
        if (ke8Var != null) {
            ke8Var.addThemeColorKeys(hashSet);
        }
        ke8 ke8Var2 = this.b;
        if (ke8Var2 != null) {
            ke8Var2.addThemeColorKeys(hashSet);
        }
    }

    @Override
    public final View createView(Context context) {
        re8[] re8VarArr;
        View view;
        uub.h(wtb.h5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = wtb.j5;
        uub.l(aVar, 5, i, null);
        boolean z = true;
        uub.l(this.actionBar, 1, i, null);
        uub.l(this.actionBar, 3, wtb.I5, null);
        this.actionBar.setBackButtonImage(2131231246);
        so5 so5Var = this.parentLayout;
        if (so5Var != null && ((ActionBarLayout) so5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f = 44.0f;
        this.actionBar.setExtraHeight(pl.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new zv5(this, (byte) 21));
        this.hasOwnBackground = true;
        r7 a = this.actionBar.w().a(0, 2131232506);
        a.N();
        a.I = new p20(this, (byte) 18);
        this.c = a;
        a.setSearchFieldHint(qf6.M0(2131745474, null));
        EditTextBoldCursor searchField = this.c.getSearchField();
        uub.X(searchField, i, null);
        uub.v(searchField, i, null);
        uub.D(searchField, wtb.Me, null);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.h = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.h;
        int i2 = wtb.Y9;
        int i3 = wtb.Z9;
        scrollSlidingTextTabStrip2.M = i2;
        scrollSlidingTextTabStrip2.N = i3;
        scrollSlidingTextTabStrip2.updateColors();
        this.actionBar.addView(this.h, sye.e(-1, 44, 83));
        this.h.setDelegate(new ap3(this, (byte) 23));
        this.y = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        qe8 qe8Var = new qe8(this, context);
        this.fragmentView = qe8Var;
        qe8Var.setWillNotDraw(false);
        ke8 ke8Var = this.a;
        ke8Var.setParentFragment(this);
        ow3 ow3Var = ke8Var.e0;
        this.d = ow3Var;
        ow3Var.setSizeNotifierLayout(qe8Var);
        for (int i4 = 0; i4 < 4; i4++) {
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        view = ke8Var.d0;
                    } else {
                        view = ke8Var.c0;
                    }
                } else {
                    view = ke8Var.b0;
                }
            } else {
                view = ke8Var.a0;
            }
            ((ViewGroup) view.getParent()).removeView(view);
        }
        FrameLayout frameLayout = ke8Var.a0;
        b66 b66Var = ke8Var.b0;
        tb tbVar = ke8Var.c0;
        View view2 = ke8Var.d0;
        ow3 ow3Var2 = ke8Var.e0;
        ke8 ke8Var2 = this.b;
        ke8Var2.a0 = frameLayout;
        ke8Var2.b0 = b66Var;
        ke8Var2.e0 = ow3Var2;
        ke8Var2.c0 = tbVar;
        ke8Var2.d0 = view2;
        ke8Var2.r0 = false;
        ke8Var2.setParentFragment(this);
        int i5 = 0;
        while (true) {
            re8VarArr = this.n;
            if (i5 >= re8VarArr.length) {
                break;
            }
            re8 re8Var = new re8(this, context);
            re8VarArr[i5] = re8Var;
            float f2 = f;
            qe8Var.addView(re8Var, sye.c(-1.0f, -1));
            if (i5 == 0) {
                re8 re8Var2 = re8VarArr[i5];
                re8Var2.a = ke8Var;
                re8Var2.d = ke8Var.L;
            } else if (i5 == 1) {
                re8 re8Var3 = re8VarArr[i5];
                re8Var3.a = ke8Var2;
                re8Var3.d = ke8Var2.L;
                re8Var3.setVisibility(8);
            }
            re8VarArr[i5].d.setScrollingTouchSlop(1);
            re8 re8Var4 = re8VarArr[i5];
            re8Var4.b = (FrameLayout) re8Var4.a.getFragmentView();
            re8VarArr[i5].d.setClipToPadding(false);
            re8 re8Var5 = re8VarArr[i5];
            re8Var5.c = re8Var5.a.getActionBar();
            re8 re8Var6 = re8VarArr[i5];
            re8Var6.addView(re8Var6.b, sye.c(-1.0f, -1));
            re8 re8Var7 = re8VarArr[i5];
            re8Var7.addView(re8Var7.c, sye.c(-2.0f, -1));
            re8VarArr[i5].c.setVisibility(8);
            re8VarArr[i5].d.setOnScrollListener(new dk1(this, re8VarArr[i5].d.getOnScrollListener(), (byte) 6));
            i5++;
            f = f2;
        }
        float f3 = f;
        qe8Var.addView(this.actionBar, sye.c(-2.0f, -1));
        qe8Var.addView(ke8Var.a0, sye.e(-1, 48, 83));
        qe8Var.addView(ke8Var.b0, sye.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        qe8Var.addView(ke8Var.c0, sye.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip3 = this.h;
        if (scrollSlidingTextTabStrip3 != null) {
            scrollSlidingTextTabStrip3.a(0, qf6.M0(2131749016, null), null);
            this.h.a(1, qf6.M0(2131750421, null), null);
            this.h.setVisibility(0);
            this.actionBar.setExtraHeight(pl.M(f3));
            int currentTabId = this.h.getCurrentTabId();
            if (currentTabId >= 0) {
                re8VarArr[0].e = currentTabId;
            }
            this.h.c();
        }
        o0(false);
        if (this.h.getCurrentTabId() != this.h.getFirstTabId()) {
            z = false;
        }
        this.e = z;
        if (pl.B(wtb.w0(null, wtb.h5, false)) >= 0.721f) {
            View view3 = this.fragmentView;
            view3.setSystemUiVisibility(view3.getSystemUiVisibility() | 8192);
        }
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.h5));
        arrayList.add(new wub(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Me));
        arrayList.add(new wub(this.c.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.j5));
        int i = wtb.Y9;
        arrayList.add(new wub(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Z9));
        arrayList.add(new wub(this.h.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.I5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.h.getSelectorDrawable()}, (vub) null, i));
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
            re8[] re8VarArr = this.n;
            if (i < re8VarArr.length) {
                re8VarArr[i].d.setPinnedSectionOffsetY((int) f);
                i++;
            } else {
                this.fragmentView.invalidate();
                return;
            }
        }
    }

    public final void o0(boolean z) {
        re8[] re8VarArr;
        int i = 0;
        while (true) {
            re8VarArr = this.n;
            if (i >= re8VarArr.length) {
                break;
            }
            re8VarArr[i].d.G0();
            i++;
        }
        re8VarArr[z ? 1 : 0].d.getAdapter();
        re8VarArr[z ? 1 : 0].d.setPinnedHeaderShadowDrawable(null);
        if (this.actionBar.getTranslationY() != 0.0f) {
            ((w86) re8VarArr[z ? 1 : 0].d.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ke8 ke8Var = this.a;
        if (ke8Var != null) {
            ke8Var.onConfigurationChanged(configuration);
        }
        ke8 ke8Var2 = this.b;
        if (ke8Var2 != null) {
            ke8Var2.onConfigurationChanged(configuration);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        ke8 ke8Var = this.a;
        if (ke8Var != null) {
            ke8Var.onFragmentDestroy();
        }
        ke8 ke8Var2 = this.b;
        if (ke8Var2 != null) {
            ke8Var2.onFragmentDestroy();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        ke8 ke8Var = this.a;
        if (ke8Var != null) {
            ke8Var.onPause();
        }
        ke8 ke8Var2 = this.b;
        if (ke8Var2 != null) {
            ke8Var2.onPause();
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
        ke8 ke8Var = this.a;
        if (ke8Var != null) {
            ke8Var.onResume();
        }
        ke8 ke8Var2 = this.b;
        if (ke8Var2 != null) {
            ke8Var2.onResume();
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
                this.c.getSearchField().setCursorColor(wtb.w0(null, wtb.j5, false));
            }
            if (this.fragmentView != null) {
                if (pl.B(wtb.w0(null, wtb.h5, false)) >= 0.721f) {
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
            ve4.g(e, true);
        }
        try {
            ke8 ke8Var = this.a;
            if (ke8Var != null && ke8Var.fragmentView != null) {
                ke8Var.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
        try {
            ke8 ke8Var2 = this.b;
            if (ke8Var2 != null && ke8Var2.fragmentView != null) {
                ke8Var2.onThemeColorsChanged();
            }
        } catch (Exception e3) {
            ve4.g(e3, true);
        }
    }
}
