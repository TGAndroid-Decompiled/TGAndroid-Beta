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
public final class ag8 extends e {
    public static final wh3 E = new wh3((byte) 2);
    public final sf8 a;
    public final sf8 b;
    public s7 c;
    public pw3 d;
    public boolean e;
    public final Paint f;
    public ScrollSlidingTextTabStrip h;
    public final zf8[] n;
    public AnimatorSet r;
    public boolean s;
    public boolean w;
    public boolean x;
    public int y;

    public ag8(HashMap hashMap, ArrayList arrayList, int i, boolean z, bw1 bw1Var) {
        super(null);
        this.e = true;
        this.f = new Paint();
        this.n = new zf8[2];
        this.a = new sf8(0, null, hashMap, arrayList, i, z, bw1Var, false);
        this.b = new sf8(1, null, hashMap, arrayList, i, z, bw1Var, false);
    }

    public static a c0(ag8 ag8Var) {
        return ag8Var.actionBar;
    }

    public static a d0(ag8 ag8Var) {
        return ag8Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        sf8 sf8Var = this.a;
        if (sf8Var != null) {
            sf8Var.addThemeColorKeys(hashSet);
        }
        sf8 sf8Var2 = this.b;
        if (sf8Var2 != null) {
            sf8Var2.addThemeColorKeys(hashSet);
        }
    }

    @Override
    public final View createView(Context context) {
        zf8[] zf8VarArr;
        View view;
        jwb.h(lvb.h5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = lvb.j5;
        jwb.l(aVar, 5, i, null);
        boolean z = true;
        jwb.l(this.actionBar, 1, i, null);
        jwb.l(this.actionBar, 3, lvb.I5, null);
        this.actionBar.setBackButtonImage(2131231246);
        zo5 zo5Var = this.parentLayout;
        if (zo5Var != null && ((ActionBarLayout) zo5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f = 44.0f;
        this.actionBar.setExtraHeight(pl.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new hw5(this, (byte) 21));
        this.hasOwnBackground = true;
        s7 a = this.actionBar.w().a(0, 2131232510);
        a.N();
        a.I = new p20(this, (byte) 19);
        this.c = a;
        a.setSearchFieldHint(ag6.M0(2131745433, null));
        EditTextBoldCursor searchField = this.c.getSearchField();
        jwb.X(searchField, i, null);
        jwb.v(searchField, i, null);
        jwb.D(searchField, lvb.Me, null);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.h = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.h;
        int i2 = lvb.Y9;
        int i3 = lvb.Z9;
        scrollSlidingTextTabStrip2.M = i2;
        scrollSlidingTextTabStrip2.N = i3;
        scrollSlidingTextTabStrip2.updateColors();
        this.actionBar.addView(this.h, j0f.e(-1, 44, 83));
        this.h.setDelegate(new or3(this));
        this.y = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        yf8 yf8Var = new yf8(this, context);
        this.fragmentView = yf8Var;
        yf8Var.setWillNotDraw(false);
        sf8 sf8Var = this.a;
        sf8Var.setParentFragment(this);
        pw3 pw3Var = sf8Var.e0;
        this.d = pw3Var;
        pw3Var.setSizeNotifierLayout(yf8Var);
        for (int i4 = 0; i4 < 4; i4++) {
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        view = sf8Var.d0;
                    } else {
                        view = sf8Var.c0;
                    }
                } else {
                    view = sf8Var.b0;
                }
            } else {
                view = sf8Var.a0;
            }
            ((ViewGroup) view.getParent()).removeView(view);
        }
        FrameLayout frameLayout = sf8Var.a0;
        k66 k66Var = sf8Var.b0;
        tb tbVar = sf8Var.c0;
        View view2 = sf8Var.d0;
        pw3 pw3Var2 = sf8Var.e0;
        sf8 sf8Var2 = this.b;
        sf8Var2.a0 = frameLayout;
        sf8Var2.b0 = k66Var;
        sf8Var2.e0 = pw3Var2;
        sf8Var2.c0 = tbVar;
        sf8Var2.d0 = view2;
        sf8Var2.r0 = false;
        sf8Var2.setParentFragment(this);
        int i5 = 0;
        while (true) {
            zf8VarArr = this.n;
            if (i5 >= zf8VarArr.length) {
                break;
            }
            zf8 zf8Var = new zf8(this, context);
            zf8VarArr[i5] = zf8Var;
            float f2 = f;
            yf8Var.addView(zf8Var, j0f.c(-1.0f, -1));
            if (i5 == 0) {
                zf8 zf8Var2 = zf8VarArr[i5];
                zf8Var2.a = sf8Var;
                zf8Var2.d = sf8Var.L;
            } else if (i5 == 1) {
                zf8 zf8Var3 = zf8VarArr[i5];
                zf8Var3.a = sf8Var2;
                zf8Var3.d = sf8Var2.L;
                zf8Var3.setVisibility(8);
            }
            zf8VarArr[i5].d.setScrollingTouchSlop(1);
            zf8 zf8Var4 = zf8VarArr[i5];
            zf8Var4.b = (FrameLayout) zf8Var4.a.getFragmentView();
            zf8VarArr[i5].d.setClipToPadding(false);
            zf8 zf8Var5 = zf8VarArr[i5];
            zf8Var5.c = zf8Var5.a.getActionBar();
            zf8 zf8Var6 = zf8VarArr[i5];
            zf8Var6.addView(zf8Var6.b, j0f.c(-1.0f, -1));
            zf8 zf8Var7 = zf8VarArr[i5];
            zf8Var7.addView(zf8Var7.c, j0f.c(-2.0f, -1));
            zf8VarArr[i5].c.setVisibility(8);
            zf8VarArr[i5].d.setOnScrollListener(new ck1(this, zf8VarArr[i5].d.getOnScrollListener(), (byte) 6));
            i5++;
            f = f2;
        }
        float f3 = f;
        yf8Var.addView(this.actionBar, j0f.c(-2.0f, -1));
        yf8Var.addView(sf8Var.a0, j0f.e(-1, 48, 83));
        yf8Var.addView(sf8Var.b0, j0f.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        yf8Var.addView(sf8Var.c0, j0f.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip3 = this.h;
        if (scrollSlidingTextTabStrip3 != null) {
            scrollSlidingTextTabStrip3.a(0, ag6.M0(2131749016, null), null);
            this.h.a(1, ag6.M0(2131750421, null), null);
            this.h.setVisibility(0);
            this.actionBar.setExtraHeight(pl.M(f3));
            int currentTabId = this.h.getCurrentTabId();
            if (currentTabId >= 0) {
                zf8VarArr[0].e = currentTabId;
            }
            this.h.c();
        }
        o0(false);
        if (this.h.getCurrentTabId() != this.h.getFirstTabId()) {
            z = false;
        }
        this.e = z;
        if (pl.B(lvb.w0(null, lvb.h5, false)) >= 0.721f) {
            View view3 = this.fragmentView;
            view3.setSystemUiVisibility(view3.getSystemUiVisibility() | 8192);
        }
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lwb(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.h5));
        arrayList.add(new lwb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Me));
        arrayList.add(new lwb(this.c.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.j5));
        int i = lvb.Y9;
        arrayList.add(new lwb(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Z9));
        arrayList.add(new lwb(this.h.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.I5));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.h.getSelectorDrawable()}, (kwb) null, i));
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
            zf8[] zf8VarArr = this.n;
            if (i < zf8VarArr.length) {
                zf8VarArr[i].d.setPinnedSectionOffsetY((int) f);
                i++;
            } else {
                this.fragmentView.invalidate();
                return;
            }
        }
    }

    public final void o0(boolean z) {
        zf8[] zf8VarArr;
        int i = 0;
        while (true) {
            zf8VarArr = this.n;
            if (i >= zf8VarArr.length) {
                break;
            }
            zf8VarArr[i].d.G0();
            i++;
        }
        zf8VarArr[z ? 1 : 0].d.getAdapter();
        zf8VarArr[z ? 1 : 0].d.setPinnedHeaderShadowDrawable(null);
        if (this.actionBar.getTranslationY() != 0.0f) {
            ((g96) zf8VarArr[z ? 1 : 0].d.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        sf8 sf8Var = this.a;
        if (sf8Var != null) {
            sf8Var.onConfigurationChanged(configuration);
        }
        sf8 sf8Var2 = this.b;
        if (sf8Var2 != null) {
            sf8Var2.onConfigurationChanged(configuration);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        sf8 sf8Var = this.a;
        if (sf8Var != null) {
            sf8Var.onFragmentDestroy();
        }
        sf8 sf8Var2 = this.b;
        if (sf8Var2 != null) {
            sf8Var2.onFragmentDestroy();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        sf8 sf8Var = this.a;
        if (sf8Var != null) {
            sf8Var.onPause();
        }
        sf8 sf8Var2 = this.b;
        if (sf8Var2 != null) {
            sf8Var2.onPause();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        s7 s7Var = this.c;
        if (s7Var != null) {
            s7Var.G(true);
            getParentActivity().getWindow().setSoftInputMode(32);
        }
        sf8 sf8Var = this.a;
        if (sf8Var != null) {
            sf8Var.onResume();
        }
        sf8 sf8Var2 = this.b;
        if (sf8Var2 != null) {
            sf8Var2.onResume();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        int i;
        try {
            super.onThemeColorsChanged();
            s7 s7Var = this.c;
            boolean z = false;
            if (s7Var != null && s7Var.getSearchField() != null) {
                this.c.getSearchField().setCursorColor(lvb.w0(null, lvb.j5, false));
            }
            if (this.fragmentView != null) {
                if (pl.B(lvb.w0(null, lvb.h5, false)) >= 0.721f) {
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
            ef4.g(e, true);
        }
        try {
            sf8 sf8Var = this.a;
            if (sf8Var != null && sf8Var.fragmentView != null) {
                sf8Var.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            ef4.g(e2, true);
        }
        try {
            sf8 sf8Var2 = this.b;
            if (sf8Var2 != null && sf8Var2.fragmentView != null) {
                sf8Var2.onThemeColorsChanged();
            }
        } catch (Exception e3) {
            ef4.g(e3, true);
        }
    }
}
