package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.ContactsActivity;
public final class uh3 extends e {
    public static final rh3 y = new rh3((byte) 0);
    public jl3 a;
    public ContactsActivity b;
    public t7 c;
    public Paint d;
    public ScrollSlidingTextTabStrip e;
    public th3[] f;
    public AnimatorSet h;
    public boolean n;
    public boolean r;
    public boolean s;
    public int w;
    public boolean x;

    public static a l0(uh3 uh3Var) {
        return uh3Var.actionBar;
    }

    public static a m0(uh3 uh3Var) {
        return uh3Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
        hashSet.add(Integer.valueOf(ave.X5));
        jl3 jl3Var = this.a;
        if (jl3Var != null) {
            jl3Var.addThemeColorKeys(hashSet);
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.addThemeColorKeys(hashSet);
        }
    }

    @Override
    public final View createView(Context context) {
        float f;
        FrameLayout simpleActionBar;
        rb9 rb9Var;
        u98 u98Var;
        ContactsActivity contactsActivity = this.b;
        jl3 jl3Var = this.a;
        th3[] th3VarArr = this.f;
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setTitle(rf6.M0(2131753641, null));
        fo5 fo5Var = this.parentLayout;
        boolean z = false;
        if (fo5Var != null && ((ActionBarLayout) fo5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f2 = 44.0f;
        this.actionBar.setExtraHeight(pm.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 12));
        this.hasOwnBackground = true;
        t7 a = this.actionBar.y().a(0, 2131232517);
        a.O();
        a.L = new n30(this, (byte) 9);
        this.c = a;
        a.setSearchFieldHint(rf6.M0(2131745365, null));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.e = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        this.actionBar.addView(this.e, g2i.e(-1, 44, 83));
        this.e.setDelegate(new b93(this));
        this.w = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        sh3 sh3Var = new sh3(this, context);
        this.fragmentView = sh3Var;
        sh3Var.setWillNotDraw(false);
        jl3Var.setParentFragment(this);
        contactsActivity.setParentFragment(this);
        int i = 0;
        while (i < th3VarArr.length) {
            th3 th3Var = new th3(this, context);
            th3VarArr[i] = th3Var;
            sh3Var.addView(th3Var, g2i.c(-1.0f, -1));
            if (i == 0) {
                th3 th3Var2 = th3VarArr[i];
                th3Var2.a = jl3Var;
                f = f2;
                th3Var2.d = jl3Var.i0[0].a;
                jl3Var.p3();
                sk3 sk3Var = jl3Var.G0;
                if (sk3Var != null) {
                    u98Var = sk3Var.e0;
                } else {
                    u98Var = null;
                }
                th3Var2.e = u98Var;
            } else {
                f = f2;
                if (i == 1) {
                    th3 th3Var3 = th3VarArr[i];
                    th3Var3.a = contactsActivity;
                    th3Var3.d = contactsActivity.d;
                    th3Var3.setVisibility(8);
                }
            }
            th3VarArr[i].d.setScrollingTouchSlop(1);
            th3 th3Var4 = th3VarArr[i];
            th3Var4.b = (FrameLayout) th3Var4.a.getFragmentView();
            th3 th3Var5 = th3VarArr[i];
            if (th3Var5.a.getActionBar() != null) {
                simpleActionBar = th3VarArr[i].a.getActionBar();
            } else {
                simpleActionBar = th3VarArr[i].a.getSimpleActionBar();
            }
            th3Var5.c = simpleActionBar;
            th3 th3Var6 = th3VarArr[i];
            th3Var6.addView(th3Var6.b, g2i.c(-1.0f, -1));
            pm.F2(th3VarArr[i].c);
            th3 th3Var7 = th3VarArr[i];
            th3Var7.addView(th3Var7.c, g2i.c(-2.0f, -1));
            th3VarArr[i].c.setVisibility(8);
            for (int i2 = 0; i2 < 2; i2++) {
                if (i2 == 0) {
                    rb9Var = th3VarArr[i].d;
                } else {
                    rb9Var = th3VarArr[i].e;
                }
                if (rb9Var != null) {
                    rb9Var.setClipToPadding(false);
                    rb9Var.setOnScrollListener(new ak1(this, rb9Var.getOnScrollListener(), (byte) 3));
                }
            }
            i++;
            f2 = f;
        }
        float f3 = f2;
        sh3Var.addView(this.actionBar, g2i.c(-2.0f, -1));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.e;
        if (scrollSlidingTextTabStrip2 != null) {
            scrollSlidingTextTabStrip2.a(0, rf6.M0(2131753644, null), null);
            this.e.a(1, rf6.M0(2131753643, null), null);
            this.e.setVisibility(0);
            this.actionBar.setExtraHeight(pm.M(f3));
            int currentTabId = this.e.getCurrentTabId();
            if (currentTabId >= 0) {
                th3VarArr[0].f = currentTabId;
            }
            this.e.c();
        }
        y0(false);
        if (this.e.getCurrentTabId() == this.e.getFirstTabId()) {
            z = true;
        }
        this.x = z;
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.C8));
        arrayList.add(new dwe(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.D8));
        arrayList.add(new dwe(this.e.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.E8));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.e.getSelectorDrawable()}, (cwe) null, ave.F8));
        arrayList.addAll(this.a.getThemeDescriptions());
        arrayList.addAll(this.b.getThemeDescriptions());
        return arrayList;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return this.x;
    }

    @Override
    public final void onFragmentDestroy() {
        jl3 jl3Var = this.a;
        if (jl3Var != null) {
            jl3Var.onFragmentDestroy();
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.onFragmentDestroy();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        jl3 jl3Var = this.a;
        if (jl3Var != null) {
            jl3Var.onPause();
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.onPause();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        jl3 jl3Var = this.a;
        if (jl3Var != null) {
            jl3Var.onResume();
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.onResume();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            jl3 jl3Var = this.a;
            if (jl3Var != null && jl3Var.fragmentView != null) {
                jl3Var.onThemeColorsChanged();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        try {
            ContactsActivity contactsActivity = this.b;
            if (contactsActivity != null && contactsActivity.fragmentView != null) {
                contactsActivity.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
    }

    public final void v0(s8d s8dVar) {
        if (gg7.O2(s8dVar)) {
            sk.t0(rf6.M0(2131751028, null), this);
        } else {
            gg7.w1(this.currentAccount).u(s8dVar.id);
            sk.t0(rf6.M0(2131743174, null), this);
        }
        finishFragment();
    }

    public final void w0(float f) {
        th3[] th3VarArr = this.f;
        this.actionBar.setTranslationY(f);
        for (int i = 0; i < th3VarArr.length; i++) {
            int i2 = (int) f;
            th3VarArr[i].d.setPinnedSectionOffsetY(i2);
            u98 u98Var = th3VarArr[i].e;
            if (u98Var != null) {
                u98Var.setPinnedSectionOffsetY(i2);
            }
        }
        this.fragmentView.invalidate();
    }

    public final void x0(s8d s8dVar) {
        if (s8dVar != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = rf6.M0(2131753646, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = pm.X2(rf6.a0("AreYouSureBlockContact2", null, 2131754072, uv2.m(0, s8dVar.first_name, s8dVar.last_name)));
            alertDialog$Builder.j(rf6.M0(2131753647, null), new y72(this, s8dVar, (byte) 25));
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            showDialog(bfVar);
            TextView textView = (TextView) bfVar.d(-1);
            if (textView != null) {
                bwe.X(textView, ave.k7, null);
            }
        }
    }

    public final void y0(boolean z) {
        rb9 rb9Var;
        th3[] th3VarArr = this.f;
        for (int i = 0; i < th3VarArr.length; i++) {
            th3VarArr[i].d.I0();
            u98 u98Var = th3VarArr[i].e;
            if (u98Var != null) {
                u98Var.I0();
            }
        }
        for (int i2 = 0; i2 < 2; i2++) {
            if (i2 == 0) {
                rb9Var = th3VarArr[z ? 1 : 0].d;
            } else {
                rb9Var = th3VarArr[z ? 1 : 0].e;
            }
            if (rb9Var != null) {
                rb9Var.getAdapter();
                rb9Var.setPinnedHeaderShadowDrawable(null);
                if (this.actionBar.getTranslationY() != 0.0f) {
                    ((l86) rb9Var.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
                }
            }
        }
    }
}
