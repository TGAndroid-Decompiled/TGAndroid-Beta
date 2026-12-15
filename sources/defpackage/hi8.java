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
public final class hi8 extends e {
    public static final ui3 E = new ui3((byte) 2);
    public final zh8 a;
    public final zh8 b;
    public t7 c;
    public lx3 d;
    public boolean e;
    public final Paint f;
    public ScrollSlidingTextTabStrip h;
    public final gi8[] n;
    public AnimatorSet r;
    public boolean s;
    public boolean w;
    public boolean x;
    public int y;

    public hi8(HashMap hashMap, ArrayList arrayList, int i, boolean z, gw1 gw1Var) {
        super(null);
        this.e = true;
        this.f = new Paint();
        this.n = new gi8[2];
        this.a = new zh8(0, null, hashMap, arrayList, i, z, gw1Var, false);
        this.b = new zh8(1, null, hashMap, arrayList, i, z, gw1Var, false);
    }

    public static a d0(hi8 hi8Var) {
        return hi8Var.actionBar;
    }

    public static a e0(hi8 hi8Var) {
        return hi8Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        zh8 zh8Var = this.a;
        if (zh8Var != null) {
            zh8Var.addThemeColorKeys(hashSet);
        }
        zh8 zh8Var2 = this.b;
        if (zh8Var2 != null) {
            zh8Var2.addThemeColorKeys(hashSet);
        }
    }

    @Override
    public final View createView(Context context) {
        gi8[] gi8VarArr;
        View view;
        ezb.h(cyb.b5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = cyb.d5;
        ezb.l(aVar, 5, i, null);
        boolean z = true;
        ezb.l(this.actionBar, 1, i, null);
        ezb.l(this.actionBar, 3, cyb.C5, null);
        this.actionBar.setBackButtonImage(2131231246);
        fr5 fr5Var = this.parentLayout;
        if (fr5Var != null && ((ActionBarLayout) fr5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f = 44.0f;
        this.actionBar.setExtraHeight(bm.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new ny5(this, (byte) 21));
        this.hasOwnBackground = true;
        t7 a = this.actionBar.x().a(0, 2131232512);
        a.N();
        a.I = new y20(this, (byte) 19);
        this.c = a;
        a.setSearchFieldHint(hi6.M0(2131745401, null));
        EditTextBoldCursor searchField = this.c.getSearchField();
        ezb.X(searchField, i, null);
        ezb.v(searchField, i, null);
        ezb.D(searchField, cyb.Ge, null);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.h = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.h;
        int i2 = cyb.S9;
        int i3 = cyb.T9;
        scrollSlidingTextTabStrip2.M = i2;
        scrollSlidingTextTabStrip2.N = i3;
        scrollSlidingTextTabStrip2.updateColors();
        this.actionBar.addView(this.h, h3f.e(-1, 44, 83));
        this.h.setDelegate(new pd3(this, (byte) 28));
        this.y = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        fi8 fi8Var = new fi8(this, context);
        this.fragmentView = fi8Var;
        fi8Var.setWillNotDraw(false);
        zh8 zh8Var = this.a;
        zh8Var.setParentFragment(this);
        lx3 lx3Var = zh8Var.e0;
        this.d = lx3Var;
        lx3Var.setSizeNotifierLayout(fi8Var);
        for (int i4 = 0; i4 < 4; i4++) {
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        view = zh8Var.d0;
                    } else {
                        view = zh8Var.c0;
                    }
                } else {
                    view = zh8Var.b0;
                }
            } else {
                view = zh8Var.a0;
            }
            ((ViewGroup) view.getParent()).removeView(view);
        }
        FrameLayout frameLayout = zh8Var.a0;
        s86 s86Var = zh8Var.b0;
        wb wbVar = zh8Var.c0;
        View view2 = zh8Var.d0;
        lx3 lx3Var2 = zh8Var.e0;
        zh8 zh8Var2 = this.b;
        zh8Var2.a0 = frameLayout;
        zh8Var2.b0 = s86Var;
        zh8Var2.e0 = lx3Var2;
        zh8Var2.c0 = wbVar;
        zh8Var2.d0 = view2;
        zh8Var2.r0 = false;
        zh8Var2.setParentFragment(this);
        int i5 = 0;
        while (true) {
            gi8VarArr = this.n;
            if (i5 >= gi8VarArr.length) {
                break;
            }
            gi8 gi8Var = new gi8(this, context);
            gi8VarArr[i5] = gi8Var;
            float f2 = f;
            fi8Var.addView(gi8Var, h3f.c(-1.0f, -1));
            if (i5 == 0) {
                gi8 gi8Var2 = gi8VarArr[i5];
                gi8Var2.a = zh8Var;
                gi8Var2.d = zh8Var.L;
            } else if (i5 == 1) {
                gi8 gi8Var3 = gi8VarArr[i5];
                gi8Var3.a = zh8Var2;
                gi8Var3.d = zh8Var2.L;
                gi8Var3.setVisibility(8);
            }
            gi8VarArr[i5].d.setScrollingTouchSlop(1);
            gi8 gi8Var4 = gi8VarArr[i5];
            gi8Var4.b = (FrameLayout) gi8Var4.a.getFragmentView();
            gi8VarArr[i5].d.setClipToPadding(false);
            gi8 gi8Var5 = gi8VarArr[i5];
            gi8Var5.c = gi8Var5.a.getActionBar();
            gi8 gi8Var6 = gi8VarArr[i5];
            gi8Var6.addView(gi8Var6.b, h3f.c(-1.0f, -1));
            gi8 gi8Var7 = gi8VarArr[i5];
            gi8Var7.addView(gi8Var7.c, h3f.c(-2.0f, -1));
            gi8VarArr[i5].c.setVisibility(8);
            gi8VarArr[i5].d.setOnScrollListener(new ok1(this, gi8VarArr[i5].d.getOnScrollListener(), (byte) 6));
            i5++;
            f = f2;
        }
        float f3 = f;
        fi8Var.addView(this.actionBar, h3f.c(-2.0f, -1));
        fi8Var.addView(zh8Var.a0, h3f.e(-1, 48, 83));
        fi8Var.addView(zh8Var.b0, h3f.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        fi8Var.addView(zh8Var.c0, h3f.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip3 = this.h;
        if (scrollSlidingTextTabStrip3 != null) {
            scrollSlidingTextTabStrip3.a(0, hi6.M0(2131748991, null), null);
            this.h.a(1, hi6.M0(2131750419, null), null);
            this.h.setVisibility(0);
            this.actionBar.setExtraHeight(bm.M(f3));
            int currentTabId = this.h.getCurrentTabId();
            if (currentTabId >= 0) {
                gi8VarArr[0].e = currentTabId;
            }
            this.h.c();
        }
        p0(false);
        if (this.h.getCurrentTabId() != this.h.getFirstTabId()) {
            z = false;
        }
        this.e = z;
        if (bm.B(cyb.v0(null, cyb.b5, false)) >= 0.721f) {
            View view3 = this.fragmentView;
            view3.setSystemUiVisibility(view3.getSystemUiVisibility() | 8192);
        }
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gzb(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.b5));
        arrayList.add(new gzb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.Ge));
        arrayList.add(new gzb(this.c.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.d5));
        int i = cyb.S9;
        arrayList.add(new gzb(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (fzb) null, i));
        arrayList.add(new gzb(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.T9));
        arrayList.add(new gzb(this.h.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.C5));
        arrayList.add(new gzb((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.h.getSelectorDrawable()}, (fzb) null, i));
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
            gi8[] gi8VarArr = this.n;
            if (i < gi8VarArr.length) {
                gi8VarArr[i].d.setPinnedSectionOffsetY((int) f);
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
        zh8 zh8Var = this.a;
        if (zh8Var != null) {
            zh8Var.onConfigurationChanged(configuration);
        }
        zh8 zh8Var2 = this.b;
        if (zh8Var2 != null) {
            zh8Var2.onConfigurationChanged(configuration);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        zh8 zh8Var = this.a;
        if (zh8Var != null) {
            zh8Var.onFragmentDestroy();
        }
        zh8 zh8Var2 = this.b;
        if (zh8Var2 != null) {
            zh8Var2.onFragmentDestroy();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        zh8 zh8Var = this.a;
        if (zh8Var != null) {
            zh8Var.onPause();
        }
        zh8 zh8Var2 = this.b;
        if (zh8Var2 != null) {
            zh8Var2.onPause();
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
        zh8 zh8Var = this.a;
        if (zh8Var != null) {
            zh8Var.onResume();
        }
        zh8 zh8Var2 = this.b;
        if (zh8Var2 != null) {
            zh8Var2.onResume();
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
                this.c.getSearchField().setCursorColor(cyb.v0(null, cyb.d5, false));
            }
            if (this.fragmentView != null) {
                if (bm.B(cyb.v0(null, cyb.b5, false)) >= 0.721f) {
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
            bg4.g(e, true);
        }
        try {
            zh8 zh8Var = this.a;
            if (zh8Var != null && zh8Var.fragmentView != null) {
                zh8Var.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            bg4.g(e2, true);
        }
        try {
            zh8 zh8Var2 = this.b;
            if (zh8Var2 != null && zh8Var2.fragmentView != null) {
                zh8Var2.onThemeColorsChanged();
            }
        } catch (Exception e3) {
            bg4.g(e3, true);
        }
    }

    public final void p0(boolean z) {
        gi8[] gi8VarArr;
        int i = 0;
        while (true) {
            gi8VarArr = this.n;
            if (i >= gi8VarArr.length) {
                break;
            }
            gi8VarArr[i].d.H0();
            i++;
        }
        gi8VarArr[z ? 1 : 0].d.getAdapter();
        gi8VarArr[z ? 1 : 0].d.setPinnedHeaderShadowDrawable(null);
        if (this.actionBar.getTranslationY() != 0.0f) {
            ((nb6) gi8VarArr[z ? 1 : 0].d.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
        }
    }
}
