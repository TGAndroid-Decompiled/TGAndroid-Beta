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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.ContactsActivity;
public final class ll3 extends e {
    public static final il3 y = new il3((byte) 0);
    public bp3 a;
    public ContactsActivity b;
    public t7 c;
    public Paint d;
    public ScrollSlidingTextTabStrip e;
    public kl3[] f;
    public AnimatorSet h;
    public boolean n;
    public boolean r;
    public boolean s;
    public int w;
    public boolean x;

    public static a l0(ll3 ll3Var) {
        return ll3Var.actionBar;
    }

    public static a m0(ll3 ll3Var) {
        return ll3Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
        hashSet.add(Integer.valueOf(j6c.X5));
        bp3 bp3Var = this.a;
        if (bp3Var != null) {
            bp3Var.addThemeColorKeys(hashSet);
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
        bn9 bn9Var;
        mca mcaVar;
        ContactsActivity contactsActivity = this.b;
        bp3 bp3Var = this.a;
        kl3[] kl3VarArr = this.f;
        this.actionBar.setBackButtonImage(2131231248);
        this.actionBar.setTitle(on6.M0(2131753673, null));
        aw5 aw5Var = this.parentLayout;
        boolean z = false;
        if (aw5Var != null && ((ActionBarLayout) aw5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f2 = 44.0f;
        this.actionBar.setExtraHeight(cm.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new xj2(this, (byte) 12));
        this.hasOwnBackground = true;
        t7 a = this.actionBar.w().a(0, 2131232516);
        a.N();
        a.L = new i30(this, (byte) 9);
        this.c = a;
        a.setSearchFieldHint(on6.M0(2131745440, null));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.e = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        this.actionBar.addView(this.e, zdf.e(-1, 44, 83));
        this.e.setDelegate(new uu6(this));
        this.w = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        jl3 jl3Var = new jl3(this, context);
        this.fragmentView = jl3Var;
        jl3Var.setWillNotDraw(false);
        bp3Var.setParentFragment(this);
        contactsActivity.setParentFragment(this);
        int i = 0;
        while (i < kl3VarArr.length) {
            kl3 kl3Var = new kl3(this, context);
            kl3VarArr[i] = kl3Var;
            jl3Var.addView(kl3Var, zdf.c(-1.0f, -1));
            if (i == 0) {
                kl3 kl3Var2 = kl3VarArr[i];
                kl3Var2.a = bp3Var;
                f = f2;
                kl3Var2.d = bp3Var.i0[0].a;
                bp3Var.p3();
                io3 io3Var = bp3Var.G0;
                if (io3Var != null) {
                    mcaVar = io3Var.e0;
                } else {
                    mcaVar = null;
                }
                kl3Var2.e = mcaVar;
            } else {
                f = f2;
                if (i == 1) {
                    kl3 kl3Var3 = kl3VarArr[i];
                    kl3Var3.a = contactsActivity;
                    kl3Var3.d = contactsActivity.d;
                    kl3Var3.setVisibility(8);
                }
            }
            kl3VarArr[i].d.setScrollingTouchSlop(1);
            kl3 kl3Var4 = kl3VarArr[i];
            kl3Var4.b = (FrameLayout) kl3Var4.a.getFragmentView();
            kl3 kl3Var5 = kl3VarArr[i];
            if (kl3Var5.a.getActionBar() != null) {
                simpleActionBar = kl3VarArr[i].a.getActionBar();
            } else {
                simpleActionBar = kl3VarArr[i].a.getSimpleActionBar();
            }
            kl3Var5.c = simpleActionBar;
            kl3 kl3Var6 = kl3VarArr[i];
            kl3Var6.addView(kl3Var6.b, zdf.c(-1.0f, -1));
            cm.E2(kl3VarArr[i].c);
            kl3 kl3Var7 = kl3VarArr[i];
            kl3Var7.addView(kl3Var7.c, zdf.c(-2.0f, -1));
            kl3VarArr[i].c.setVisibility(8);
            for (int i2 = 0; i2 < 2; i2++) {
                if (i2 == 0) {
                    bn9Var = kl3VarArr[i].d;
                } else {
                    bn9Var = kl3VarArr[i].e;
                }
                if (bn9Var != null) {
                    bn9Var.setClipToPadding(false);
                    bn9Var.setOnScrollListener(new kl1(this, bn9Var.getOnScrollListener(), (byte) 3));
                }
            }
            i++;
            f2 = f;
        }
        float f3 = f2;
        jl3Var.addView(this.actionBar, zdf.c(-2.0f, -1));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.e;
        if (scrollSlidingTextTabStrip2 != null) {
            scrollSlidingTextTabStrip2.a(0, on6.M0(2131753676, null), null);
            this.e.a(1, on6.M0(2131753675, null), null);
            this.e.setVisibility(0);
            this.actionBar.setExtraHeight(cm.M(f3));
            int currentTabId = this.e.getCurrentTabId();
            if (currentTabId >= 0) {
                kl3VarArr[0].f = currentTabId;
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
        arrayList.add(new o7c(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.C8));
        arrayList.add(new o7c(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.D8));
        arrayList.add(new o7c(this.e.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.E8));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.e.getSelectorDrawable()}, (n7c) null, j6c.F8));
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
        bp3 bp3Var = this.a;
        if (bp3Var != null) {
            bp3Var.onFragmentDestroy();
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
        bp3 bp3Var = this.a;
        if (bp3Var != null) {
            bp3Var.onPause();
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.onPause();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        bp3 bp3Var = this.a;
        if (bp3Var != null) {
            bp3Var.onResume();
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
            bp3 bp3Var = this.a;
            if (bp3Var != null && bp3Var.fragmentView != null) {
                bp3Var.onThemeColorsChanged();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
        try {
            ContactsActivity contactsActivity = this.b;
            if (contactsActivity != null && contactsActivity.fragmentView != null) {
                contactsActivity.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
    }

    public final void v0(TLRPC.User user) {
        if (ep7.K2(user)) {
            ek.t0(on6.M0(2131751064, null), this);
        } else {
            ep7.s1(this.currentAccount).u(user.id);
            ek.t0(on6.M0(2131743283, null), this);
        }
        finishFragment();
    }

    public final void w0(float f) {
        kl3[] kl3VarArr = this.f;
        this.actionBar.setTranslationY(f);
        for (int i = 0; i < kl3VarArr.length; i++) {
            int i2 = (int) f;
            kl3VarArr[i].d.setPinnedSectionOffsetY(i2);
            mca mcaVar = kl3VarArr[i].e;
            if (mcaVar != null) {
                mcaVar.setPinnedSectionOffsetY(i2);
            }
        }
        this.fragmentView.invalidate();
    }

    public final void x0(TLRPC.User user) {
        if (user != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = on6.M0(2131753678, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = cm.V2(on6.a0("AreYouSureBlockContact2", null, 2131754104, gz2.m(0, user.first_name, user.last_name)));
            alertDialog$Builder.j(on6.M0(2131753679, null), new oa2(this, user, (byte) 24));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            showDialog(eeVar);
            TextView textView = (TextView) eeVar.d(-1);
            if (textView != null) {
                m7c.X(textView, j6c.k7, null);
            }
        }
    }

    public final void y0(boolean z) {
        bn9 bn9Var;
        kl3[] kl3VarArr = this.f;
        for (int i = 0; i < kl3VarArr.length; i++) {
            kl3VarArr[i].d.I0();
            mca mcaVar = kl3VarArr[i].e;
            if (mcaVar != null) {
                mcaVar.I0();
            }
        }
        for (int i2 = 0; i2 < 2; i2++) {
            if (i2 == 0) {
                bn9Var = kl3VarArr[z ? 1 : 0].d;
            } else {
                bn9Var = kl3VarArr[z ? 1 : 0].e;
            }
            if (bn9Var != null) {
                bn9Var.getAdapter();
                bn9Var.setPinnedHeaderShadowDrawable(null);
                if (this.actionBar.getTranslationY() != 0.0f) {
                    ((ug6) bn9Var.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
                }
            }
        }
    }
}
