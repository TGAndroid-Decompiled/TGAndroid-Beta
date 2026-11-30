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
public final class rb8 extends e {
    public static final hg3 E = new hg3((byte) 2);
    public final jb8 a;
    public final jb8 b;
    public r7 c;
    public su3 d;
    public boolean e;
    public final Paint f;
    public ScrollSlidingTextTabStrip h;
    public final qb8[] n;
    public AnimatorSet r;
    public boolean s;
    public boolean w;
    public boolean x;
    public int y;

    public rb8(HashMap hashMap, ArrayList arrayList, int i, boolean z, cv1 cv1Var) {
        super(null);
        this.e = true;
        this.f = new Paint();
        this.n = new qb8[2];
        this.a = new jb8(0, null, hashMap, arrayList, i, z, cv1Var, false);
        this.b = new jb8(1, null, hashMap, arrayList, i, z, cv1Var, false);
    }

    public static a a0(rb8 rb8Var) {
        return rb8Var.actionBar;
    }

    public static a b0(rb8 rb8Var) {
        return rb8Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        jb8 jb8Var = this.a;
        if (jb8Var != null) {
            jb8Var.addThemeColorKeys(hashSet);
        }
        jb8 jb8Var2 = this.b;
        if (jb8Var2 != null) {
            jb8Var2.addThemeColorKeys(hashSet);
        }
    }

    @Override
    public final View createView(Context context) {
        qb8[] qb8VarArr;
        View view;
        nrb.h(pqb.h5, null, this.actionBar);
        a aVar = this.actionBar;
        int i = pqb.j5;
        nrb.l(aVar, 5, i, null);
        boolean z = true;
        nrb.l(this.actionBar, 1, i, null);
        nrb.l(this.actionBar, 3, pqb.I5, null);
        this.actionBar.setBackButtonImage(2131231246);
        vl5 vl5Var = this.parentLayout;
        if (vl5Var != null && ((ActionBarLayout) vl5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f = 44.0f;
        this.actionBar.setExtraHeight(gl.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new ym5(this, (byte) 22));
        this.hasOwnBackground = true;
        r7 a = this.actionBar.u().a(0, 2131232505);
        a.N();
        a.I = new q10(this, (byte) 18);
        this.c = a;
        a.setSearchFieldHint(sc6.M0(2131745481, null));
        EditTextBoldCursor searchField = this.c.getSearchField();
        nrb.X(searchField, i, null);
        nrb.v(searchField, i, null);
        nrb.D(searchField, pqb.Me, null);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.h = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.h;
        int i2 = pqb.Y9;
        int i3 = pqb.Z9;
        scrollSlidingTextTabStrip2.M = i2;
        scrollSlidingTextTabStrip2.N = i3;
        scrollSlidingTextTabStrip2.updateColors();
        this.actionBar.addView(this.h, que.e(-1, 44, 83));
        this.h.setDelegate(new jj3(this, (byte) 26));
        this.y = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        pb8 pb8Var = new pb8(this, context);
        this.fragmentView = pb8Var;
        pb8Var.setWillNotDraw(false);
        jb8 jb8Var = this.a;
        jb8Var.setParentFragment(this);
        su3 su3Var = jb8Var.e0;
        this.d = su3Var;
        su3Var.setSizeNotifierLayout(pb8Var);
        for (int i4 = 0; i4 < 4; i4++) {
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        view = jb8Var.d0;
                    } else {
                        view = jb8Var.c0;
                    }
                } else {
                    view = jb8Var.b0;
                }
            } else {
                view = jb8Var.a0;
            }
            ((ViewGroup) view.getParent()).removeView(view);
        }
        FrameLayout frameLayout = jb8Var.a0;
        f36 f36Var = jb8Var.b0;
        sb sbVar = jb8Var.c0;
        View view2 = jb8Var.d0;
        su3 su3Var2 = jb8Var.e0;
        jb8 jb8Var2 = this.b;
        jb8Var2.a0 = frameLayout;
        jb8Var2.b0 = f36Var;
        jb8Var2.e0 = su3Var2;
        jb8Var2.c0 = sbVar;
        jb8Var2.d0 = view2;
        jb8Var2.r0 = false;
        jb8Var2.setParentFragment(this);
        int i5 = 0;
        while (true) {
            qb8VarArr = this.n;
            if (i5 >= qb8VarArr.length) {
                break;
            }
            qb8 qb8Var = new qb8(this, context);
            qb8VarArr[i5] = qb8Var;
            float f2 = f;
            pb8Var.addView(qb8Var, que.c(-1.0f, -1));
            if (i5 == 0) {
                qb8 qb8Var2 = qb8VarArr[i5];
                qb8Var2.c = jb8Var;
                qb8Var2.f = jb8Var.L;
            } else if (i5 == 1) {
                qb8 qb8Var3 = qb8VarArr[i5];
                qb8Var3.c = jb8Var2;
                qb8Var3.f = jb8Var2.L;
                qb8Var3.setVisibility(8);
            }
            ((l99) qb8VarArr[i5].f).setScrollingTouchSlop(1);
            qb8 qb8Var4 = qb8VarArr[i5];
            qb8Var4.d = (FrameLayout) ((jb8) qb8Var4.c).getFragmentView();
            ((l99) qb8VarArr[i5].f).setClipToPadding(false);
            qb8 qb8Var5 = qb8VarArr[i5];
            qb8Var5.e = ((jb8) qb8Var5.c).getActionBar();
            qb8 qb8Var6 = qb8VarArr[i5];
            qb8Var6.addView((FrameLayout) qb8Var6.d, que.c(-1.0f, -1));
            qb8 qb8Var7 = qb8VarArr[i5];
            qb8Var7.addView((a) qb8Var7.e, que.c(-2.0f, -1));
            ((a) qb8VarArr[i5].e).setVisibility(8);
            ((l99) qb8VarArr[i5].f).setOnScrollListener(new dj1(this, ((l99) qb8VarArr[i5].f).getOnScrollListener(), (byte) 6));
            i5++;
            f = f2;
        }
        float f3 = f;
        pb8Var.addView(this.actionBar, que.c(-2.0f, -1));
        pb8Var.addView(jb8Var.a0, que.e(-1, 48, 83));
        pb8Var.addView(jb8Var.b0, que.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        pb8Var.addView(jb8Var.c0, que.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip3 = this.h;
        if (scrollSlidingTextTabStrip3 != null) {
            scrollSlidingTextTabStrip3.a(0, sc6.M0(2131749016, null), null);
            this.h.a(1, sc6.M0(2131750421, null), null);
            this.h.setVisibility(0);
            this.actionBar.setExtraHeight(gl.M(f3));
            int currentTabId = this.h.getCurrentTabId();
            if (currentTabId >= 0) {
                qb8VarArr[0].b = currentTabId;
            }
            this.h.c();
        }
        m0(false);
        if (this.h.getCurrentTabId() != this.h.getFirstTabId()) {
            z = false;
        }
        this.e = z;
        if (gl.B(pqb.w0(null, pqb.h5, false)) >= 0.721f) {
            View view3 = this.fragmentView;
            view3.setSystemUiVisibility(view3.getSystemUiVisibility() | 8192);
        }
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.h5));
        arrayList.add(new prb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Me));
        arrayList.add(new prb(this.c.getSearchField(), 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.j5));
        int i = pqb.Y9;
        arrayList.add(new prb(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.h.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.Z9));
        arrayList.add(new prb(this.h.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.I5));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.h.getSelectorDrawable()}, (orb) null, i));
        arrayList.addAll(this.a.getThemeDescriptions());
        arrayList.addAll(this.b.getThemeDescriptions());
        return arrayList;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return this.e;
    }

    public final void k0(String str) {
        this.c.getSearchField().setText(str);
        this.c.getSearchField().setSelection(str.length());
        this.actionBar.D();
    }

    public final void l0(float f) {
        this.actionBar.setTranslationY(f);
        int i = 0;
        while (true) {
            qb8[] qb8VarArr = this.n;
            if (i < qb8VarArr.length) {
                ((l99) qb8VarArr[i].f).setPinnedSectionOffsetY((int) f);
                i++;
            } else {
                this.fragmentView.invalidate();
                return;
            }
        }
    }

    public final void m0(boolean z) {
        qb8[] qb8VarArr;
        int i = 0;
        while (true) {
            qb8VarArr = this.n;
            if (i >= qb8VarArr.length) {
                break;
            }
            ((l99) qb8VarArr[i].f).F0();
            i++;
        }
        ((l99) qb8VarArr[z ? 1 : 0].f).getAdapter();
        ((l99) qb8VarArr[z ? 1 : 0].f).setPinnedHeaderShadowDrawable(null);
        if (this.actionBar.getTranslationY() != 0.0f) {
            ((a66) ((l99) qb8VarArr[z ? 1 : 0].f).getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        jb8 jb8Var = this.a;
        if (jb8Var != null) {
            jb8Var.onConfigurationChanged(configuration);
        }
        jb8 jb8Var2 = this.b;
        if (jb8Var2 != null) {
            jb8Var2.onConfigurationChanged(configuration);
        }
    }

    @Override
    public final void onFragmentDestroy() {
        jb8 jb8Var = this.a;
        if (jb8Var != null) {
            jb8Var.onFragmentDestroy();
        }
        jb8 jb8Var2 = this.b;
        if (jb8Var2 != null) {
            jb8Var2.onFragmentDestroy();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        jb8 jb8Var = this.a;
        if (jb8Var != null) {
            jb8Var.onPause();
        }
        jb8 jb8Var2 = this.b;
        if (jb8Var2 != null) {
            jb8Var2.onPause();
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
        jb8 jb8Var = this.a;
        if (jb8Var != null) {
            jb8Var.onResume();
        }
        jb8 jb8Var2 = this.b;
        if (jb8Var2 != null) {
            jb8Var2.onResume();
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
                this.c.getSearchField().setCursorColor(pqb.w0(null, pqb.j5, false));
            }
            if (this.fragmentView != null) {
                if (gl.B(pqb.w0(null, pqb.h5, false)) >= 0.721f) {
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
            yc4.g(e, true);
        }
        try {
            jb8 jb8Var = this.a;
            if (jb8Var != null && jb8Var.fragmentView != null) {
                jb8Var.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            yc4.g(e2, true);
        }
        try {
            jb8 jb8Var2 = this.b;
            if (jb8Var2 != null && jb8Var2.fragmentView != null) {
                jb8Var2.onThemeColorsChanged();
            }
        } catch (Exception e3) {
            yc4.g(e3, true);
        }
    }
}
