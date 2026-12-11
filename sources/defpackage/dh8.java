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
public final class dh8 extends e {
    public static final hi3 E = new hi3((byte) 2);
    public final vg8 a;
    public final vg8 b;
    public t7 c;
    public vw3 d;
    public boolean e;
    public final Paint f;
    public ScrollSlidingTextTabStrip h;
    public final ch8[] n;
    public AnimatorSet r;
    public boolean s;
    public boolean w;
    public boolean x;
    public int y;

    public dh8(HashMap hashMap, ArrayList arrayList, int i, boolean z, hw1 hw1Var) {
        super(null);
        this.e = true;
        this.f = new Paint();
        this.n = new ch8[2];
        this.a = new vg8(0, null, hashMap, arrayList, i, z, hw1Var, false);
        this.b = new vg8(1, null, hashMap, arrayList, i, z, hw1Var, false);
    }

    public static a d0(dh8 dh8Var) {
        return dh8Var.actionBar;
    }

    public static a e0(dh8 dh8Var) {
        return dh8Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        vg8 vg8Var = this.a;
        if (vg8Var != null) {
            vg8Var.addThemeColorKeys(hashSet);
        }
        vg8 vg8Var2 = this.b;
        if (vg8Var2 != null) {
            vg8Var2.addThemeColorKeys(hashSet);
        }
    }

    @Override
    public final View createView(Context context) {
        ch8[] ch8VarArr;
        View view;
        hxb.h(jwb.h5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = jwb.j5;
        hxb.l(aVar, 5, i, null);
        boolean z = true;
        hxb.l(this.actionBar, 1, i, null);
        hxb.l(this.actionBar, 3, jwb.I5, null);
        this.actionBar.setBackButtonImage(2131231246);
        iq5 iq5Var = this.parentLayout;
        if (iq5Var != null && ((ActionBarLayout) iq5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f = 44.0f;
        this.actionBar.setExtraHeight(am.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new px5(this, (byte) 21));
        this.hasOwnBackground = true;
        t7 a = this.actionBar.x().a(0, 2131232512);
        a.N();
        a.I = new y20(this, (byte) 19);
        this.c = a;
        a.setSearchFieldHint(jh6.M0(2131745417, null));
        EditTextBoldCursor searchField = this.c.getSearchField();
        hxb.X(searchField, i, null);
        hxb.v(searchField, i, null);
        hxb.D(searchField, jwb.Me, null);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.h = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.h;
        int i2 = jwb.Y9;
        int i3 = jwb.Z9;
        scrollSlidingTextTabStrip2.M = i2;
        scrollSlidingTextTabStrip2.N = i3;
        scrollSlidingTextTabStrip2.updateColors();
        this.actionBar.addView(this.h, b1f.e(-1, 44, 83));
        this.h.setDelegate(new w64(this, (byte) 26));
        this.y = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        bh8 bh8Var = new bh8(this, context);
        this.fragmentView = bh8Var;
        bh8Var.setWillNotDraw(false);
        vg8 vg8Var = this.a;
        vg8Var.setParentFragment(this);
        vw3 vw3Var = vg8Var.e0;
        this.d = vw3Var;
        vw3Var.setSizeNotifierLayout(bh8Var);
        for (int i4 = 0; i4 < 4; i4++) {
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        view = vg8Var.d0;
                    } else {
                        view = vg8Var.c0;
                    }
                } else {
                    view = vg8Var.b0;
                }
            } else {
                view = vg8Var.a0;
            }
            ((ViewGroup) view.getParent()).removeView(view);
        }
        FrameLayout frameLayout = vg8Var.a0;
        u76 u76Var = vg8Var.b0;
        vb vbVar = vg8Var.c0;
        View view2 = vg8Var.d0;
        vw3 vw3Var2 = vg8Var.e0;
        vg8 vg8Var2 = this.b;
        vg8Var2.a0 = frameLayout;
        vg8Var2.b0 = u76Var;
        vg8Var2.e0 = vw3Var2;
        vg8Var2.c0 = vbVar;
        vg8Var2.d0 = view2;
        vg8Var2.r0 = false;
        vg8Var2.setParentFragment(this);
        int i5 = 0;
        while (true) {
            ch8VarArr = this.n;
            if (i5 >= ch8VarArr.length) {
                break;
            }
            ch8 ch8Var = new ch8(this, context);
            ch8VarArr[i5] = ch8Var;
            float f2 = f;
            bh8Var.addView(ch8Var, b1f.c(-1.0f, -1));
            if (i5 == 0) {
                ch8 ch8Var2 = ch8VarArr[i5];
                ch8Var2.a = vg8Var;
                ch8Var2.d = vg8Var.L;
            } else if (i5 == 1) {
                ch8 ch8Var3 = ch8VarArr[i5];
                ch8Var3.a = vg8Var2;
                ch8Var3.d = vg8Var2.L;
                ch8Var3.setVisibility(8);
            }
            ch8VarArr[i5].d.setScrollingTouchSlop(1);
            ch8 ch8Var4 = ch8VarArr[i5];
            ch8Var4.b = (FrameLayout) ch8Var4.a.getFragmentView();
            ch8VarArr[i5].d.setClipToPadding(false);
            ch8 ch8Var5 = ch8VarArr[i5];
            ch8Var5.c = ch8Var5.a.getActionBar();
            ch8 ch8Var6 = ch8VarArr[i5];
            ch8Var6.addView(ch8Var6.b, b1f.c(-1.0f, -1));
            ch8 ch8Var7 = ch8VarArr[i5];
            ch8Var7.addView(ch8Var7.c, b1f.c(-2.0f, -1));
            ch8VarArr[i5].c.setVisibility(8);
            ch8VarArr[i5].d.setOnScrollListener(new lk1(this, ch8VarArr[i5].d.getOnScrollListener(), (byte) 6));
            i5++;
            f = f2;
        }
        float f3 = f;
        bh8Var.addView(this.actionBar, b1f.c(-2.0f, -1));
        bh8Var.addView(vg8Var.a0, b1f.e(-1, 48, 83));
        bh8Var.addView(vg8Var.b0, b1f.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        bh8Var.addView(vg8Var.c0, b1f.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip3 = this.h;
        if (scrollSlidingTextTabStrip3 != null) {
            scrollSlidingTextTabStrip3.a(0, jh6.M0(2131749000, null), null);
            this.h.a(1, jh6.M0(2131750423, null), null);
            this.h.setVisibility(0);
            this.actionBar.setExtraHeight(am.M(f3));
            int currentTabId = this.h.getCurrentTabId();
            if (currentTabId >= 0) {
                ch8VarArr[0].e = currentTabId;
            }
            this.h.c();
        }
        p0(false);
        if (this.h.getCurrentTabId() != this.h.getFirstTabId()) {
            z = false;
        }
        this.e = z;
        if (am.B(jwb.x0(null, jwb.h5, false)) >= 0.721f) {
            View view3 = this.fragmentView;
            view3.setSystemUiVisibility(view3.getSystemUiVisibility() | 8192);
        }
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.h5));
        arrayList.add(new jxb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Me));
        arrayList.add(new jxb(this.c.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.j5));
        int i = jwb.Y9;
        arrayList.add(new jxb(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Z9));
        arrayList.add(new jxb(this.h.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.I5));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.h.getSelectorDrawable()}, (ixb) null, i));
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
        this.actionBar.G();
    }

    public final void o0(float f) {
        this.actionBar.setTranslationY(f);
        int i = 0;
        while (true) {
            ch8[] ch8VarArr = this.n;
            if (i < ch8VarArr.length) {
                ch8VarArr[i].d.setPinnedSectionOffsetY((int) f);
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
        vg8 vg8Var = this.a;
        if (vg8Var != null) {
            vg8Var.onConfigurationChanged(configuration);
        }
        vg8 vg8Var2 = this.b;
        if (vg8Var2 != null) {
            vg8Var2.onConfigurationChanged(configuration);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        vg8 vg8Var = this.a;
        if (vg8Var != null) {
            vg8Var.onFragmentDestroy();
        }
        vg8 vg8Var2 = this.b;
        if (vg8Var2 != null) {
            vg8Var2.onFragmentDestroy();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        vg8 vg8Var = this.a;
        if (vg8Var != null) {
            vg8Var.onPause();
        }
        vg8 vg8Var2 = this.b;
        if (vg8Var2 != null) {
            vg8Var2.onPause();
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
        vg8 vg8Var = this.a;
        if (vg8Var != null) {
            vg8Var.onResume();
        }
        vg8 vg8Var2 = this.b;
        if (vg8Var2 != null) {
            vg8Var2.onResume();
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
                this.c.getSearchField().setCursorColor(jwb.x0(null, jwb.j5, false));
            }
            if (this.fragmentView != null) {
                if (am.B(jwb.x0(null, jwb.h5, false)) >= 0.721f) {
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
            lf4.g(e, true);
        }
        try {
            vg8 vg8Var = this.a;
            if (vg8Var != null && vg8Var.fragmentView != null) {
                vg8Var.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            lf4.g(e2, true);
        }
        try {
            vg8 vg8Var2 = this.b;
            if (vg8Var2 != null && vg8Var2.fragmentView != null) {
                vg8Var2.onThemeColorsChanged();
            }
        } catch (Exception e3) {
            lf4.g(e3, true);
        }
    }

    public final void p0(boolean z) {
        ch8[] ch8VarArr;
        int i = 0;
        while (true) {
            ch8VarArr = this.n;
            if (i >= ch8VarArr.length) {
                break;
            }
            ch8VarArr[i].d.G0();
            i++;
        }
        ch8VarArr[z ? 1 : 0].d.getAdapter();
        ch8VarArr[z ? 1 : 0].d.setPinnedHeaderShadowDrawable(null);
        if (this.actionBar.getTranslationY() != 0.0f) {
            ((pa6) ch8VarArr[z ? 1 : 0].d.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
        }
    }
}
