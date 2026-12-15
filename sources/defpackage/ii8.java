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
public final class ii8 extends e {
    public static final ui3 E = new ui3((byte) 2);
    public final ai8 a;
    public final ai8 b;
    public t7 c;
    public mx3 d;
    public boolean e;
    public final Paint f;
    public ScrollSlidingTextTabStrip h;
    public final hi8[] n;
    public AnimatorSet r;
    public boolean s;
    public boolean w;
    public boolean x;
    public int y;

    public ii8(HashMap hashMap, ArrayList arrayList, int i, boolean z, gw1 gw1Var) {
        super(null);
        this.e = true;
        this.f = new Paint();
        this.n = new hi8[2];
        this.a = new ai8(0, null, hashMap, arrayList, i, z, gw1Var, false);
        this.b = new ai8(1, null, hashMap, arrayList, i, z, gw1Var, false);
    }

    public static a d0(ii8 ii8Var) {
        return ii8Var.actionBar;
    }

    public static a e0(ii8 ii8Var) {
        return ii8Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        ai8 ai8Var = this.a;
        if (ai8Var != null) {
            ai8Var.addThemeColorKeys(hashSet);
        }
        ai8 ai8Var2 = this.b;
        if (ai8Var2 != null) {
            ai8Var2.addThemeColorKeys(hashSet);
        }
    }

    @Override
    public final View createView(Context context) {
        hi8[] hi8VarArr;
        View view;
        gzb.h(eyb.b5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = eyb.d5;
        gzb.l(aVar, 5, i, null);
        boolean z = true;
        gzb.l(this.actionBar, 1, i, null);
        gzb.l(this.actionBar, 3, eyb.C5, null);
        this.actionBar.setBackButtonImage(2131231246);
        gr5 gr5Var = this.parentLayout;
        if (gr5Var != null && ((ActionBarLayout) gr5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f = 44.0f;
        this.actionBar.setExtraHeight(bm.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new oy5(this, (byte) 21));
        this.hasOwnBackground = true;
        t7 a = this.actionBar.x().a(0, 2131232512);
        a.N();
        a.I = new y20(this, (byte) 19);
        this.c = a;
        a.setSearchFieldHint(ii6.M0(2131745401, null));
        EditTextBoldCursor searchField = this.c.getSearchField();
        gzb.X(searchField, i, null);
        gzb.v(searchField, i, null);
        gzb.D(searchField, eyb.Ge, null);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.h = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.h;
        int i2 = eyb.S9;
        int i3 = eyb.T9;
        scrollSlidingTextTabStrip2.M = i2;
        scrollSlidingTextTabStrip2.N = i3;
        scrollSlidingTextTabStrip2.updateColors();
        this.actionBar.addView(this.h, j3f.e(-1, 44, 83));
        this.h.setDelegate(new pd3(this, (byte) 28));
        this.y = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        gi8 gi8Var = new gi8(this, context);
        this.fragmentView = gi8Var;
        gi8Var.setWillNotDraw(false);
        ai8 ai8Var = this.a;
        ai8Var.setParentFragment(this);
        mx3 mx3Var = ai8Var.e0;
        this.d = mx3Var;
        mx3Var.setSizeNotifierLayout(gi8Var);
        for (int i4 = 0; i4 < 4; i4++) {
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        view = ai8Var.d0;
                    } else {
                        view = ai8Var.c0;
                    }
                } else {
                    view = ai8Var.b0;
                }
            } else {
                view = ai8Var.a0;
            }
            ((ViewGroup) view.getParent()).removeView(view);
        }
        FrameLayout frameLayout = ai8Var.a0;
        t86 t86Var = ai8Var.b0;
        wb wbVar = ai8Var.c0;
        View view2 = ai8Var.d0;
        mx3 mx3Var2 = ai8Var.e0;
        ai8 ai8Var2 = this.b;
        ai8Var2.a0 = frameLayout;
        ai8Var2.b0 = t86Var;
        ai8Var2.e0 = mx3Var2;
        ai8Var2.c0 = wbVar;
        ai8Var2.d0 = view2;
        ai8Var2.r0 = false;
        ai8Var2.setParentFragment(this);
        int i5 = 0;
        while (true) {
            hi8VarArr = this.n;
            if (i5 >= hi8VarArr.length) {
                break;
            }
            hi8 hi8Var = new hi8(this, context);
            hi8VarArr[i5] = hi8Var;
            float f2 = f;
            gi8Var.addView(hi8Var, j3f.c(-1.0f, -1));
            if (i5 == 0) {
                hi8 hi8Var2 = hi8VarArr[i5];
                hi8Var2.a = ai8Var;
                hi8Var2.d = ai8Var.L;
            } else if (i5 == 1) {
                hi8 hi8Var3 = hi8VarArr[i5];
                hi8Var3.a = ai8Var2;
                hi8Var3.d = ai8Var2.L;
                hi8Var3.setVisibility(8);
            }
            hi8VarArr[i5].d.setScrollingTouchSlop(1);
            hi8 hi8Var4 = hi8VarArr[i5];
            hi8Var4.b = (FrameLayout) hi8Var4.a.getFragmentView();
            hi8VarArr[i5].d.setClipToPadding(false);
            hi8 hi8Var5 = hi8VarArr[i5];
            hi8Var5.c = hi8Var5.a.getActionBar();
            hi8 hi8Var6 = hi8VarArr[i5];
            hi8Var6.addView(hi8Var6.b, j3f.c(-1.0f, -1));
            hi8 hi8Var7 = hi8VarArr[i5];
            hi8Var7.addView(hi8Var7.c, j3f.c(-2.0f, -1));
            hi8VarArr[i5].c.setVisibility(8);
            hi8VarArr[i5].d.setOnScrollListener(new ok1(this, hi8VarArr[i5].d.getOnScrollListener(), (byte) 6));
            i5++;
            f = f2;
        }
        float f3 = f;
        gi8Var.addView(this.actionBar, j3f.c(-2.0f, -1));
        gi8Var.addView(ai8Var.a0, j3f.e(-1, 48, 83));
        gi8Var.addView(ai8Var.b0, j3f.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        gi8Var.addView(ai8Var.c0, j3f.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip3 = this.h;
        if (scrollSlidingTextTabStrip3 != null) {
            scrollSlidingTextTabStrip3.a(0, ii6.M0(2131748991, null), null);
            this.h.a(1, ii6.M0(2131750419, null), null);
            this.h.setVisibility(0);
            this.actionBar.setExtraHeight(bm.M(f3));
            int currentTabId = this.h.getCurrentTabId();
            if (currentTabId >= 0) {
                hi8VarArr[0].e = currentTabId;
            }
            this.h.c();
        }
        p0(false);
        if (this.h.getCurrentTabId() != this.h.getFirstTabId()) {
            z = false;
        }
        this.e = z;
        if (bm.B(eyb.v0(null, eyb.b5, false)) >= 0.721f) {
            View view3 = this.fragmentView;
            view3.setSystemUiVisibility(view3.getSystemUiVisibility() | 8192);
        }
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new izb(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.b5));
        arrayList.add(new izb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.Ge));
        arrayList.add(new izb(this.c.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.d5));
        int i = eyb.S9;
        arrayList.add(new izb(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (hzb) null, i));
        arrayList.add(new izb(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.T9));
        arrayList.add(new izb(this.h.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.C5));
        arrayList.add(new izb((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.h.getSelectorDrawable()}, (hzb) null, i));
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
            hi8[] hi8VarArr = this.n;
            if (i < hi8VarArr.length) {
                hi8VarArr[i].d.setPinnedSectionOffsetY((int) f);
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
        ai8 ai8Var = this.a;
        if (ai8Var != null) {
            ai8Var.onConfigurationChanged(configuration);
        }
        ai8 ai8Var2 = this.b;
        if (ai8Var2 != null) {
            ai8Var2.onConfigurationChanged(configuration);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        ai8 ai8Var = this.a;
        if (ai8Var != null) {
            ai8Var.onFragmentDestroy();
        }
        ai8 ai8Var2 = this.b;
        if (ai8Var2 != null) {
            ai8Var2.onFragmentDestroy();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        ai8 ai8Var = this.a;
        if (ai8Var != null) {
            ai8Var.onPause();
        }
        ai8 ai8Var2 = this.b;
        if (ai8Var2 != null) {
            ai8Var2.onPause();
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
        ai8 ai8Var = this.a;
        if (ai8Var != null) {
            ai8Var.onResume();
        }
        ai8 ai8Var2 = this.b;
        if (ai8Var2 != null) {
            ai8Var2.onResume();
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
                this.c.getSearchField().setCursorColor(eyb.v0(null, eyb.d5, false));
            }
            if (this.fragmentView != null) {
                if (bm.B(eyb.v0(null, eyb.b5, false)) >= 0.721f) {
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
            ai8 ai8Var = this.a;
            if (ai8Var != null && ai8Var.fragmentView != null) {
                ai8Var.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
        try {
            ai8 ai8Var2 = this.b;
            if (ai8Var2 != null && ai8Var2.fragmentView != null) {
                ai8Var2.onThemeColorsChanged();
            }
        } catch (Exception e3) {
            cg4.g(e3, true);
        }
    }

    public final void p0(boolean z) {
        hi8[] hi8VarArr;
        int i = 0;
        while (true) {
            hi8VarArr = this.n;
            if (i >= hi8VarArr.length) {
                break;
            }
            hi8VarArr[i].d.H0();
            i++;
        }
        hi8VarArr[z ? 1 : 0].d.getAdapter();
        hi8VarArr[z ? 1 : 0].d.setPinnedHeaderShadowDrawable(null);
        if (this.actionBar.getTranslationY() != 0.0f) {
            ((ob6) hi8VarArr[z ? 1 : 0].d.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
        }
    }
}
