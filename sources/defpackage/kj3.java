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
public final class kj3 extends e {
    public static final hj3 y = new hj3((byte) 0);
    public zm3 a;
    public ContactsActivity b;
    public r7 c;
    public Paint d;
    public ScrollSlidingTextTabStrip e;
    public jj3[] f;
    public AnimatorSet h;
    public boolean n;
    public boolean r;
    public boolean s;
    public int w;
    public boolean x;

    public static a m0(kj3 kj3Var) {
        return kj3Var.actionBar;
    }

    public static a n0(kj3 kj3Var) {
        return kj3Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
        hashSet.add(Integer.valueOf(aje.X5));
        zm3 zm3Var = this.a;
        if (zm3Var != null) {
            zm3Var.addThemeColorKeys(hashSet);
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.addThemeColorKeys(hashSet);
        }
    }

    @Override
    public final View createView(Context context) {
        FrameLayout simpleActionBar;
        kf9 kf9Var;
        sc8 sc8Var;
        ContactsActivity contactsActivity = this.b;
        zm3 zm3Var = this.a;
        jj3[] jj3VarArr = this.f;
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setTitle(ki6.M0(2131753641, null));
        jr5 jr5Var = this.parentLayout;
        boolean z = false;
        if (jr5Var != null && ((ActionBarLayout) jr5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f = 44.0f;
        this.actionBar.setExtraHeight(nm.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new fi2(this, (byte) 12));
        this.hasOwnBackground = true;
        r7 a = this.actionBar.y().a(0, 2131232517);
        a.N();
        a.L = new s30(this, (byte) 9);
        this.c = a;
        a.setSearchFieldHint(ki6.M0(2131745398, null));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.e = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        this.actionBar.addView(this.e, nqh.e(-1, 44, 83));
        this.e.setDelegate(new ae3(this, (byte) 2));
        this.w = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        ij3 ij3Var = new ij3(this, context);
        this.fragmentView = ij3Var;
        ij3Var.setWillNotDraw(false);
        zm3Var.setParentFragment(this);
        contactsActivity.setParentFragment(this);
        int i = 0;
        while (i < jj3VarArr.length) {
            jj3 jj3Var = new jj3(this, context);
            jj3VarArr[i] = jj3Var;
            float f2 = f;
            ij3Var.addView(jj3Var, nqh.c(-1.0f, -1));
            if (i == 0) {
                jj3 jj3Var2 = jj3VarArr[i];
                jj3Var2.a = zm3Var;
                jj3Var2.d = zm3Var.i0[0].a;
                zm3Var.p3();
                hm3 hm3Var = zm3Var.G0;
                if (hm3Var != null) {
                    sc8Var = hm3Var.e0;
                } else {
                    sc8Var = null;
                }
                jj3Var2.e = sc8Var;
            } else if (i == 1) {
                jj3 jj3Var3 = jj3VarArr[i];
                jj3Var3.a = contactsActivity;
                jj3Var3.d = contactsActivity.d;
                jj3Var3.setVisibility(8);
            }
            jj3VarArr[i].d.setScrollingTouchSlop(1);
            jj3 jj3Var4 = jj3VarArr[i];
            jj3Var4.b = (FrameLayout) jj3Var4.a.getFragmentView();
            jj3 jj3Var5 = jj3VarArr[i];
            if (jj3Var5.a.getActionBar() != null) {
                simpleActionBar = jj3VarArr[i].a.getActionBar();
            } else {
                simpleActionBar = jj3VarArr[i].a.getSimpleActionBar();
            }
            jj3Var5.c = simpleActionBar;
            jj3 jj3Var6 = jj3VarArr[i];
            jj3Var6.addView(jj3Var6.b, nqh.c(-1.0f, -1));
            nm.F2(jj3VarArr[i].c);
            jj3 jj3Var7 = jj3VarArr[i];
            jj3Var7.addView(jj3Var7.c, nqh.c(-2.0f, -1));
            jj3VarArr[i].c.setVisibility(8);
            for (int i2 = 0; i2 < 2; i2++) {
                if (i2 == 0) {
                    kf9Var = jj3VarArr[i].d;
                } else {
                    kf9Var = jj3VarArr[i].e;
                }
                if (kf9Var != null) {
                    kf9Var.setClipToPadding(false);
                    kf9Var.setOnScrollListener(new rk1(this, kf9Var.getOnScrollListener(), (byte) 3));
                }
            }
            i++;
            f = f2;
        }
        float f3 = f;
        ij3Var.addView(this.actionBar, nqh.c(-2.0f, -1));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.e;
        if (scrollSlidingTextTabStrip2 != null) {
            scrollSlidingTextTabStrip2.a(0, ki6.M0(2131753644, null), null);
            this.e.a(1, ki6.M0(2131753643, null), null);
            this.e.setVisibility(0);
            this.actionBar.setExtraHeight(nm.M(f3));
            int currentTabId = this.e.getCurrentTabId();
            if (currentTabId >= 0) {
                jj3VarArr[0].f = currentTabId;
            }
            this.e.c();
        }
        z0(false);
        if (this.e.getCurrentTabId() == this.e.getFirstTabId()) {
            z = true;
        }
        this.x = z;
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.C8));
        arrayList.add(new eke(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.D8));
        arrayList.add(new eke(this.e.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.E8));
        arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.e.getSelectorDrawable()}, (dke) null, aje.F8));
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
        zm3 zm3Var = this.a;
        if (zm3Var != null) {
            zm3Var.onFragmentDestroy();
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
        zm3 zm3Var = this.a;
        if (zm3Var != null) {
            zm3Var.onPause();
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.onPause();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        zm3 zm3Var = this.a;
        if (zm3Var != null) {
            zm3Var.onResume();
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
            zm3 zm3Var = this.a;
            if (zm3Var != null && zm3Var.fragmentView != null) {
                zm3Var.onThemeColorsChanged();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
        try {
            ContactsActivity contactsActivity = this.b;
            if (contactsActivity != null && contactsActivity.fragmentView != null) {
                contactsActivity.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
    }

    public final void w0(qzc qzcVar) {
        if (gj7.O2(qzcVar)) {
            qk.t0(ki6.M0(2131751028, null), this);
        } else {
            gj7.w1(this.currentAccount).u(qzcVar.id);
            qk.t0(ki6.M0(2131743210, null), this);
        }
        finishFragment();
    }

    public final void x0(float f) {
        jj3[] jj3VarArr = this.f;
        this.actionBar.setTranslationY(f);
        for (int i = 0; i < jj3VarArr.length; i++) {
            int i2 = (int) f;
            jj3VarArr[i].d.setPinnedSectionOffsetY(i2);
            sc8 sc8Var = jj3VarArr[i].e;
            if (sc8Var != null) {
                sc8Var.setPinnedSectionOffsetY(i2);
            }
        }
        this.fragmentView.invalidate();
    }

    public final void y0(qzc qzcVar) {
        if (qzcVar != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ki6.M0(2131753646, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = nm.X2(ki6.a0("AreYouSureBlockContact2", null, 2131754072, hx2.m(0, qzcVar.first_name, qzcVar.last_name)));
            alertDialog$Builder.j(ki6.M0(2131753647, null), new e92(this, qzcVar, (byte) 25));
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
            showDialog(zeVar);
            TextView textView = (TextView) zeVar.d(-1);
            if (textView != null) {
                cke.X(textView, aje.k7, null);
            }
        }
    }

    public final void z0(boolean z) {
        kf9 kf9Var;
        jj3[] jj3VarArr = this.f;
        for (int i = 0; i < jj3VarArr.length; i++) {
            jj3VarArr[i].d.I0();
            sc8 sc8Var = jj3VarArr[i].e;
            if (sc8Var != null) {
                sc8Var.I0();
            }
        }
        for (int i2 = 0; i2 < 2; i2++) {
            if (i2 == 0) {
                kf9Var = jj3VarArr[z ? 1 : 0].d;
            } else {
                kf9Var = jj3VarArr[z ? 1 : 0].e;
            }
            if (kf9Var != null) {
                kf9Var.getAdapter();
                kf9Var.setPinnedHeaderShadowDrawable(null);
                if (this.actionBar.getTranslationY() != 0.0f) {
                    ((tb6) kf9Var.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
                }
            }
        }
    }
}
