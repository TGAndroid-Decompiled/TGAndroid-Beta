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
public final class nm3 extends e {
    public static final km3 y = new km3((byte) 0);
    public eq3 a;
    public ContactsActivity b;
    public t7 c;
    public Paint d;
    public ScrollSlidingTextTabStrip e;
    public mm3[] f;
    public AnimatorSet h;
    public boolean n;
    public boolean r;
    public boolean s;
    public int w;
    public boolean x;

    public static a l0(nm3 nm3Var) {
        return nm3Var.actionBar;
    }

    public static a m0(nm3 nm3Var) {
        return nm3Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
        hashSet.add(Integer.valueOf(d7c.X5));
        eq3 eq3Var = this.a;
        if (eq3Var != null) {
            eq3Var.addThemeColorKeys(hashSet);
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
        un9 un9Var;
        bda bdaVar;
        ContactsActivity contactsActivity = this.b;
        eq3 eq3Var = this.a;
        mm3[] mm3VarArr = this.f;
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setTitle(uo6.M0(2131753641, null));
        dx5 dx5Var = this.parentLayout;
        boolean z = false;
        if (dx5Var != null && ((ActionBarLayout) dx5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f2 = 44.0f;
        this.actionBar.setExtraHeight(cn.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new zk2(this, (byte) 12));
        this.hasOwnBackground = true;
        t7 a = this.actionBar.z().a(0, 2131232517);
        a.N();
        a.L = new j40(this, (byte) 9);
        this.c = a;
        a.setSearchFieldHint(uo6.M0(2131745398, null));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.e = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        this.actionBar.addView(this.e, eff.e(-1, 44, 83));
        this.e.setDelegate(new bw6(this));
        this.w = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        lm3 lm3Var = new lm3(this, context);
        this.fragmentView = lm3Var;
        lm3Var.setWillNotDraw(false);
        eq3Var.setParentFragment(this);
        contactsActivity.setParentFragment(this);
        int i = 0;
        while (i < mm3VarArr.length) {
            mm3 mm3Var = new mm3(this, context);
            mm3VarArr[i] = mm3Var;
            lm3Var.addView(mm3Var, eff.c(-1.0f, -1));
            if (i == 0) {
                mm3 mm3Var2 = mm3VarArr[i];
                mm3Var2.a = eq3Var;
                f = f2;
                mm3Var2.d = eq3Var.i0[0].a;
                eq3Var.p3();
                lp3 lp3Var = eq3Var.G0;
                if (lp3Var != null) {
                    bdaVar = lp3Var.e0;
                } else {
                    bdaVar = null;
                }
                mm3Var2.e = bdaVar;
            } else {
                f = f2;
                if (i == 1) {
                    mm3 mm3Var3 = mm3VarArr[i];
                    mm3Var3.a = contactsActivity;
                    mm3Var3.d = contactsActivity.d;
                    mm3Var3.setVisibility(8);
                }
            }
            mm3VarArr[i].d.setScrollingTouchSlop(1);
            mm3 mm3Var4 = mm3VarArr[i];
            mm3Var4.b = (FrameLayout) mm3Var4.a.getFragmentView();
            mm3 mm3Var5 = mm3VarArr[i];
            if (mm3Var5.a.getActionBar() != null) {
                simpleActionBar = mm3VarArr[i].a.getActionBar();
            } else {
                simpleActionBar = mm3VarArr[i].a.getSimpleActionBar();
            }
            mm3Var5.c = simpleActionBar;
            mm3 mm3Var6 = mm3VarArr[i];
            mm3Var6.addView(mm3Var6.b, eff.c(-1.0f, -1));
            cn.F2(mm3VarArr[i].c);
            mm3 mm3Var7 = mm3VarArr[i];
            mm3Var7.addView(mm3Var7.c, eff.c(-2.0f, -1));
            mm3VarArr[i].c.setVisibility(8);
            for (int i2 = 0; i2 < 2; i2++) {
                if (i2 == 0) {
                    un9Var = mm3VarArr[i].d;
                } else {
                    un9Var = mm3VarArr[i].e;
                }
                if (un9Var != null) {
                    un9Var.setClipToPadding(false);
                    un9Var.setOnScrollListener(new gm1(this, un9Var.getOnScrollListener(), (byte) 3));
                }
            }
            i++;
            f2 = f;
        }
        float f3 = f2;
        lm3Var.addView(this.actionBar, eff.c(-2.0f, -1));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.e;
        if (scrollSlidingTextTabStrip2 != null) {
            scrollSlidingTextTabStrip2.a(0, uo6.M0(2131753644, null), null);
            this.e.a(1, uo6.M0(2131753643, null), null);
            this.e.setVisibility(0);
            this.actionBar.setExtraHeight(cn.M(f3));
            int currentTabId = this.e.getCurrentTabId();
            if (currentTabId >= 0) {
                mm3VarArr[0].f = currentTabId;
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
        arrayList.add(new h8c(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.C8));
        arrayList.add(new h8c(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.D8));
        arrayList.add(new h8c(this.e.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.E8));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.e.getSelectorDrawable()}, (g8c) null, d7c.F8));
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
        eq3 eq3Var = this.a;
        if (eq3Var != null) {
            eq3Var.onFragmentDestroy();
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
        eq3 eq3Var = this.a;
        if (eq3Var != null) {
            eq3Var.onPause();
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.onPause();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        eq3 eq3Var = this.a;
        if (eq3Var != null) {
            eq3Var.onResume();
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
            eq3 eq3Var = this.a;
            if (eq3Var != null && eq3Var.fragmentView != null) {
                eq3Var.onThemeColorsChanged();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
        try {
            ContactsActivity contactsActivity = this.b;
            if (contactsActivity != null && contactsActivity.fragmentView != null) {
                contactsActivity.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
    }

    public final void w0(TLRPC.User user) {
        if (cq7.O2(user)) {
            el.t0(uo6.M0(2131751028, null), this);
        } else {
            cq7.w1(this.currentAccount).u(user.id);
            el.t0(uo6.M0(2131743210, null), this);
        }
        finishFragment();
    }

    public final void x0(float f) {
        mm3[] mm3VarArr = this.f;
        this.actionBar.setTranslationY(f);
        for (int i = 0; i < mm3VarArr.length; i++) {
            int i2 = (int) f;
            mm3VarArr[i].d.setPinnedSectionOffsetY(i2);
            bda bdaVar = mm3VarArr[i].e;
            if (bdaVar != null) {
                bdaVar.setPinnedSectionOffsetY(i2);
            }
        }
        this.fragmentView.invalidate();
    }

    public final void y0(TLRPC.User user) {
        if (user != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = uo6.M0(2131753646, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = cn.W2(uo6.a0("AreYouSureBlockContact2", null, 2131754072, h03.m(0, user.first_name, user.last_name)));
            alertDialog$Builder.j(uo6.M0(2131753647, null), new jb2(this, user, (byte) 24));
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
            showDialog(efVar);
            TextView textView = (TextView) efVar.d(-1);
            if (textView != null) {
                f8c.X(textView, d7c.k7, null);
            }
        }
    }

    public final void z0(boolean z) {
        un9 un9Var;
        mm3[] mm3VarArr = this.f;
        for (int i = 0; i < mm3VarArr.length; i++) {
            mm3VarArr[i].d.I0();
            bda bdaVar = mm3VarArr[i].e;
            if (bdaVar != null) {
                bdaVar.I0();
            }
        }
        for (int i2 = 0; i2 < 2; i2++) {
            if (i2 == 0) {
                un9Var = mm3VarArr[z ? 1 : 0].d;
            } else {
                un9Var = mm3VarArr[z ? 1 : 0].e;
            }
            if (un9Var != null) {
                un9Var.getAdapter();
                un9Var.setPinnedHeaderShadowDrawable(null);
                if (this.actionBar.getTranslationY() != 0.0f) {
                    ((bi6) un9Var.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
                }
            }
        }
    }
}
