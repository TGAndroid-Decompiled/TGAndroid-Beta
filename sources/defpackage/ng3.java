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
public final class ng3 extends e {
    public static final kg3 y = new kg3((byte) 0);
    public gk3 a;
    public ContactsActivity b;
    public r7 c;
    public Paint d;
    public ScrollSlidingTextTabStrip e;
    public mg3[] f;
    public AnimatorSet h;
    public boolean n;
    public boolean r;
    public boolean s;
    public int w;
    public boolean x;

    public static a d0(ng3 ng3Var) {
        return ng3Var.actionBar;
    }

    public static a e0(ng3 ng3Var) {
        return ng3Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
        hashSet.add(Integer.valueOf(xrb.d6));
        gk3 gk3Var = this.a;
        if (gk3Var != null) {
            gk3Var.addThemeColorKeys(hashSet);
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.addThemeColorKeys(hashSet);
        }
    }

    @Override
    public final View createView(Context context) {
        float f;
        ra9 ra9Var;
        yz9 yz9Var;
        ContactsActivity contactsActivity = this.b;
        gk3 gk3Var = this.a;
        mg3[] mg3VarArr = this.f;
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setTitle(xd6.M0(2131753672, null));
        zm5 zm5Var = this.parentLayout;
        boolean z = false;
        if (zm5Var != null && ((ActionBarLayout) zm5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f2 = 44.0f;
        this.actionBar.setExtraHeight(hl.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new ug2(this, (byte) 12));
        this.hasOwnBackground = true;
        r7 a = this.actionBar.t().a(0, 2131232505);
        a.N();
        a.I = new q10(this, (byte) 9);
        this.c = a;
        a.setSearchFieldHint(xd6.M0(2131745556, null));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.e = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        this.actionBar.addView(this.e, rwe.e(-1, 44, 83));
        this.e.setDelegate(new pdd(this, (byte) 28));
        this.w = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        lg3 lg3Var = new lg3(this, context);
        this.fragmentView = lg3Var;
        lg3Var.setWillNotDraw(false);
        gk3Var.setParentFragment(this);
        contactsActivity.setParentFragment(this);
        int i = 0;
        while (i < mg3VarArr.length) {
            mg3 mg3Var = new mg3(this, context);
            mg3VarArr[i] = mg3Var;
            lg3Var.addView(mg3Var, rwe.c(-1.0f, -1));
            if (i == 0) {
                mg3 mg3Var2 = mg3VarArr[i];
                mg3Var2.a = gk3Var;
                f = f2;
                mg3Var2.d = gk3Var.f0[0].a;
                gk3Var.h3();
                mj3 mj3Var = gk3Var.D0;
                if (mj3Var != null) {
                    yz9Var = mj3Var.b0;
                } else {
                    yz9Var = null;
                }
                mg3Var2.e = yz9Var;
            } else {
                f = f2;
                if (i == 1) {
                    mg3 mg3Var3 = mg3VarArr[i];
                    mg3Var3.a = contactsActivity;
                    mg3Var3.d = contactsActivity.d;
                    mg3Var3.setVisibility(8);
                }
            }
            mg3VarArr[i].d.setScrollingTouchSlop(1);
            mg3 mg3Var4 = mg3VarArr[i];
            mg3Var4.b = (FrameLayout) mg3Var4.a.getFragmentView();
            mg3 mg3Var5 = mg3VarArr[i];
            mg3Var5.c = mg3Var5.a.getActionBar();
            mg3 mg3Var6 = mg3VarArr[i];
            mg3Var6.addView(mg3Var6.b, rwe.c(-1.0f, -1));
            hl.C2(mg3VarArr[i].c);
            mg3 mg3Var7 = mg3VarArr[i];
            mg3Var7.addView(mg3Var7.c, rwe.c(-2.0f, -1));
            mg3VarArr[i].c.setVisibility(8);
            for (int i2 = 0; i2 < 2; i2++) {
                if (i2 == 0) {
                    ra9Var = mg3VarArr[i].d;
                } else {
                    ra9Var = mg3VarArr[i].e;
                }
                if (ra9Var != null) {
                    ra9Var.setClipToPadding(false);
                    ra9Var.setOnScrollListener(new dj1(this, ra9Var.getOnScrollListener(), (byte) 3));
                }
            }
            i++;
            f2 = f;
        }
        float f3 = f2;
        lg3Var.addView(this.actionBar, rwe.c(-2.0f, -1));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.e;
        if (scrollSlidingTextTabStrip2 != null) {
            scrollSlidingTextTabStrip2.a(0, xd6.M0(2131753675, null), null);
            this.e.a(1, xd6.M0(2131753674, null), null);
            this.e.setVisibility(0);
            this.actionBar.setExtraHeight(hl.M(f3));
            int currentTabId = this.e.getCurrentTabId();
            if (currentTabId >= 0) {
                mg3VarArr[0].f = currentTabId;
            }
            this.e.c();
        }
        q0(false);
        if (this.e.getCurrentTabId() == this.e.getFirstTabId()) {
            z = true;
        }
        this.x = z;
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xsb(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.I8));
        arrayList.add(new xsb(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.J8));
        arrayList.add(new xsb(this.e.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.K8));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.e.getSelectorDrawable()}, (wsb) null, xrb.L8));
        arrayList.addAll(this.a.getThemeDescriptions());
        arrayList.addAll(this.b.getThemeDescriptions());
        return arrayList;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return this.x;
    }

    public final void n0(TLRPC.User user) {
        if (ef7.K2(user)) {
            jj.t0(xd6.M0(2131751062, null), this);
        } else {
            ef7.s1(this.currentAccount).u(user.id);
            jj.t0(xd6.M0(2131743408, null), this);
        }
        finishFragment();
    }

    public final void o0(float f) {
        mg3[] mg3VarArr = this.f;
        this.actionBar.setTranslationY(f);
        for (int i = 0; i < mg3VarArr.length; i++) {
            int i2 = (int) f;
            mg3VarArr[i].d.setPinnedSectionOffsetY(i2);
            yz9 yz9Var = mg3VarArr[i].e;
            if (yz9Var != null) {
                yz9Var.setPinnedSectionOffsetY(i2);
            }
        }
        this.fragmentView.invalidate();
    }

    @Override
    public final void onFragmentDestroy() {
        gk3 gk3Var = this.a;
        if (gk3Var != null) {
            gk3Var.onFragmentDestroy();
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
        gk3 gk3Var = this.a;
        if (gk3Var != null) {
            gk3Var.onPause();
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.onPause();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        gk3 gk3Var = this.a;
        if (gk3Var != null) {
            gk3Var.onResume();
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
            gk3 gk3Var = this.a;
            if (gk3Var != null && gk3Var.fragmentView != null) {
                gk3Var.onThemeColorsChanged();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
        try {
            ContactsActivity contactsActivity = this.b;
            if (contactsActivity != null && contactsActivity.fragmentView != null) {
                contactsActivity.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
    }

    public final void p0(TLRPC.User user) {
        if (user != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = xd6.M0(2131753677, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            idVar.U = hl.T2(xd6.a0("AreYouSureBlockContact2", null, 2131754104, wv2.m(0, user.first_name, user.last_name)));
            alertDialog$Builder.j(xd6.M0(2131753678, null), new x72(this, user, (byte) 23));
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
            showDialog(idVar);
            TextView textView = (TextView) idVar.c(-1);
            if (textView != null) {
                vsb.X(textView, xrb.q7, null);
            }
        }
    }

    public final void q0(boolean z) {
        ra9 ra9Var;
        mg3[] mg3VarArr = this.f;
        for (int i = 0; i < mg3VarArr.length; i++) {
            mg3VarArr[i].d.F0();
            yz9 yz9Var = mg3VarArr[i].e;
            if (yz9Var != null) {
                yz9Var.F0();
            }
        }
        for (int i2 = 0; i2 < 2; i2++) {
            if (i2 == 0) {
                ra9Var = mg3VarArr[z ? 1 : 0].d;
            } else {
                ra9Var = mg3VarArr[z ? 1 : 0].e;
            }
            if (ra9Var != null) {
                ra9Var.getAdapter();
                ra9Var.setPinnedHeaderShadowDrawable(null);
                if (this.actionBar.getTranslationY() != 0.0f) {
                    ((e76) ra9Var.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
                }
            }
        }
    }
}
