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
public final class ac8 extends e {
    public static final hh3 E = new hh3((byte) 2);
    public final sb8 a;
    public final sb8 b;
    public r7 c;
    public qv3 d;
    public boolean e;
    public final Paint f;
    public ScrollSlidingTextTabStrip h;
    public final zb8[] n;
    public AnimatorSet r;
    public boolean s;
    public boolean w;
    public boolean x;
    public int y;

    public ac8(HashMap hashMap, ArrayList arrayList, int i, boolean z, zv1 zv1Var) {
        super(null);
        this.e = true;
        this.f = new Paint();
        this.n = new zb8[2];
        this.a = new sb8(0, null, hashMap, arrayList, i, z, zv1Var, false);
        this.b = new sb8(1, null, hashMap, arrayList, i, z, zv1Var, false);
    }

    public static a c0(ac8 ac8Var) {
        return ac8Var.actionBar;
    }

    public static a d0(ac8 ac8Var) {
        return ac8Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        sb8 sb8Var = this.a;
        if (sb8Var != null) {
            sb8Var.addThemeColorKeys(hashSet);
        }
        sb8 sb8Var2 = this.b;
        if (sb8Var2 != null) {
            sb8Var2.addThemeColorKeys(hashSet);
        }
    }

    @Override
    public final View createView(Context context) {
        zb8[] zb8VarArr;
        View view;
        asb.h(brb.h5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = brb.j5;
        asb.l(aVar, 5, i, null);
        boolean z = true;
        asb.l(this.actionBar, 1, i, null);
        asb.l(this.actionBar, 3, brb.I5, null);
        this.actionBar.setBackButtonImage(2131231244);
        qm5 qm5Var = this.parentLayout;
        if (qm5Var != null && ((ActionBarLayout) qm5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f = 44.0f;
        this.actionBar.setExtraHeight(hm.L(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new tn5(this, (byte) 22));
        this.hasOwnBackground = true;
        r7 a = this.actionBar.u().a(0, 2131232503);
        a.N();
        a.I = new q20(this, (byte) 18);
        this.c = a;
        a.setSearchFieldHint(nd6.M0(2131745457, null));
        EditTextBoldCursor searchField = this.c.getSearchField();
        asb.X(searchField, i, null);
        asb.v(searchField, i, null);
        asb.D(searchField, brb.Me, null);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.h = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.h;
        int i2 = brb.Y9;
        int i3 = brb.Z9;
        scrollSlidingTextTabStrip2.M = i2;
        scrollSlidingTextTabStrip2.N = i3;
        scrollSlidingTextTabStrip2.updateColors();
        this.actionBar.addView(this.h, dve.e(-1, 44, 83));
        this.h.setDelegate(new a54(this, (byte) 24));
        this.y = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        yb8 yb8Var = new yb8(this, context);
        this.fragmentView = yb8Var;
        yb8Var.setWillNotDraw(false);
        sb8 sb8Var = this.a;
        sb8Var.setParentFragment(this);
        qv3 qv3Var = sb8Var.e0;
        this.d = qv3Var;
        qv3Var.setSizeNotifierLayout(yb8Var);
        for (int i4 = 0; i4 < 4; i4++) {
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        view = sb8Var.d0;
                    } else {
                        view = sb8Var.c0;
                    }
                } else {
                    view = sb8Var.b0;
                }
            } else {
                view = sb8Var.a0;
            }
            ((ViewGroup) view.getParent()).removeView(view);
        }
        FrameLayout frameLayout = sb8Var.a0;
        a46 a46Var = sb8Var.b0;
        tb tbVar = sb8Var.c0;
        View view2 = sb8Var.d0;
        qv3 qv3Var2 = sb8Var.e0;
        sb8 sb8Var2 = this.b;
        sb8Var2.a0 = frameLayout;
        sb8Var2.b0 = a46Var;
        sb8Var2.e0 = qv3Var2;
        sb8Var2.c0 = tbVar;
        sb8Var2.d0 = view2;
        sb8Var2.r0 = false;
        sb8Var2.setParentFragment(this);
        int i5 = 0;
        while (true) {
            zb8VarArr = this.n;
            if (i5 >= zb8VarArr.length) {
                break;
            }
            zb8 zb8Var = new zb8(this, context);
            zb8VarArr[i5] = zb8Var;
            float f2 = f;
            yb8Var.addView(zb8Var, dve.c(-1.0f, -1));
            if (i5 == 0) {
                zb8 zb8Var2 = zb8VarArr[i5];
                zb8Var2.c = sb8Var;
                zb8Var2.f = sb8Var.L;
            } else if (i5 == 1) {
                zb8 zb8Var3 = zb8VarArr[i5];
                zb8Var3.c = sb8Var2;
                zb8Var3.f = sb8Var2.L;
                zb8Var3.setVisibility(8);
            }
            ((u99) zb8VarArr[i5].f).setScrollingTouchSlop(1);
            zb8 zb8Var4 = zb8VarArr[i5];
            zb8Var4.d = (FrameLayout) ((sb8) zb8Var4.c).getFragmentView();
            ((u99) zb8VarArr[i5].f).setClipToPadding(false);
            zb8 zb8Var5 = zb8VarArr[i5];
            zb8Var5.e = ((sb8) zb8Var5.c).getActionBar();
            zb8 zb8Var6 = zb8VarArr[i5];
            zb8Var6.addView((FrameLayout) zb8Var6.d, dve.c(-1.0f, -1));
            zb8 zb8Var7 = zb8VarArr[i5];
            zb8Var7.addView((a) zb8Var7.e, dve.c(-2.0f, -1));
            ((a) zb8VarArr[i5].e).setVisibility(8);
            ((u99) zb8VarArr[i5].f).setOnScrollListener(new ck1(this, ((u99) zb8VarArr[i5].f).getOnScrollListener(), (byte) 6));
            i5++;
            f = f2;
        }
        float f3 = f;
        yb8Var.addView(this.actionBar, dve.c(-2.0f, -1));
        yb8Var.addView(sb8Var.a0, dve.e(-1, 48, 83));
        yb8Var.addView(sb8Var.b0, dve.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        yb8Var.addView(sb8Var.c0, dve.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip3 = this.h;
        if (scrollSlidingTextTabStrip3 != null) {
            scrollSlidingTextTabStrip3.a(0, nd6.M0(2131748992, null), null);
            this.h.a(1, nd6.M0(2131750397, null), null);
            this.h.setVisibility(0);
            this.actionBar.setExtraHeight(hm.L(f3));
            int currentTabId = this.h.getCurrentTabId();
            if (currentTabId >= 0) {
                zb8VarArr[0].b = currentTabId;
            }
            this.h.c();
        }
        o0(false);
        if (this.h.getCurrentTabId() != this.h.getFirstTabId()) {
            z = false;
        }
        this.e = z;
        if (hm.B(brb.w0(null, brb.h5, false)) >= 0.721f) {
            View view3 = this.fragmentView;
            view3.setSystemUiVisibility(view3.getSystemUiVisibility() | 8192);
        }
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.h5));
        arrayList.add(new csb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Me));
        arrayList.add(new csb(this.c.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.j5));
        int i = brb.Y9;
        arrayList.add(new csb(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.Z9));
        arrayList.add(new csb(this.h.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.I5));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.h.getSelectorDrawable()}, (bsb) null, i));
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
        this.actionBar.E();
    }

    public final void n0(float f) {
        this.actionBar.setTranslationY(f);
        int i = 0;
        while (true) {
            zb8[] zb8VarArr = this.n;
            if (i < zb8VarArr.length) {
                ((u99) zb8VarArr[i].f).setPinnedSectionOffsetY((int) f);
                i++;
            } else {
                this.fragmentView.invalidate();
                return;
            }
        }
    }

    public final void o0(boolean z) {
        zb8[] zb8VarArr;
        int i = 0;
        while (true) {
            zb8VarArr = this.n;
            if (i >= zb8VarArr.length) {
                break;
            }
            ((u99) zb8VarArr[i].f).E0();
            i++;
        }
        ((u99) zb8VarArr[z ? 1 : 0].f).getAdapter();
        ((u99) zb8VarArr[z ? 1 : 0].f).setPinnedHeaderShadowDrawable(null);
        if (this.actionBar.getTranslationY() != 0.0f) {
            ((v66) ((u99) zb8VarArr[z ? 1 : 0].f).getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        sb8 sb8Var = this.a;
        if (sb8Var != null) {
            sb8Var.onConfigurationChanged(configuration);
        }
        sb8 sb8Var2 = this.b;
        if (sb8Var2 != null) {
            sb8Var2.onConfigurationChanged(configuration);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        sb8 sb8Var = this.a;
        if (sb8Var != null) {
            sb8Var.onFragmentDestroy();
        }
        sb8 sb8Var2 = this.b;
        if (sb8Var2 != null) {
            sb8Var2.onFragmentDestroy();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        sb8 sb8Var = this.a;
        if (sb8Var != null) {
            sb8Var.onPause();
        }
        sb8 sb8Var2 = this.b;
        if (sb8Var2 != null) {
            sb8Var2.onPause();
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
        sb8 sb8Var = this.a;
        if (sb8Var != null) {
            sb8Var.onResume();
        }
        sb8 sb8Var2 = this.b;
        if (sb8Var2 != null) {
            sb8Var2.onResume();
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
                this.c.getSearchField().setCursorColor(brb.w0(null, brb.j5, false));
            }
            if (this.fragmentView != null) {
                if (hm.B(brb.w0(null, brb.h5, false)) >= 0.721f) {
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
            fd4.g(e, true);
        }
        try {
            sb8 sb8Var = this.a;
            if (sb8Var != null && sb8Var.fragmentView != null) {
                sb8Var.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
        try {
            sb8 sb8Var2 = this.b;
            if (sb8Var2 != null && sb8Var2.fragmentView != null) {
                sb8Var2.onThemeColorsChanged();
            }
        } catch (Exception e3) {
            fd4.g(e3, true);
        }
    }
}
