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
public final class pm3 extends e {
    public static final mm3 y = new mm3((byte) 0);
    public gq3 a;
    public ContactsActivity b;
    public t7 c;
    public Paint d;
    public ScrollSlidingTextTabStrip e;
    public om3[] f;
    public AnimatorSet h;
    public boolean n;
    public boolean r;
    public boolean s;
    public int w;
    public boolean x;

    public static a l0(pm3 pm3Var) {
        return pm3Var.actionBar;
    }

    public static a m0(pm3 pm3Var) {
        return pm3Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
        hashSet.add(Integer.valueOf(l8c.X5));
        gq3 gq3Var = this.a;
        if (gq3Var != null) {
            gq3Var.addThemeColorKeys(hashSet);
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
        uo9 uo9Var;
        bea beaVar;
        ContactsActivity contactsActivity = this.b;
        gq3 gq3Var = this.a;
        om3[] om3VarArr = this.f;
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setTitle(xo6.M0(2131753641, null));
        hx5 hx5Var = this.parentLayout;
        boolean z = false;
        if (hx5Var != null && ((ActionBarLayout) hx5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f2 = 44.0f;
        this.actionBar.setExtraHeight(cn.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new bl2(this, (byte) 12));
        this.hasOwnBackground = true;
        t7 a = this.actionBar.y().a(0, 2131232517);
        a.N();
        a.L = new j40(this, (byte) 9);
        this.c = a;
        a.setSearchFieldHint(xo6.M0(2131745395, null));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.e = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        this.actionBar.addView(this.e, mgf.e(-1, 44, 83));
        this.e.setDelegate(new ew6(this));
        this.w = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        nm3 nm3Var = new nm3(this, context);
        this.fragmentView = nm3Var;
        nm3Var.setWillNotDraw(false);
        gq3Var.setParentFragment(this);
        contactsActivity.setParentFragment(this);
        int i = 0;
        while (i < om3VarArr.length) {
            om3 om3Var = new om3(this, context);
            om3VarArr[i] = om3Var;
            nm3Var.addView(om3Var, mgf.c(-1.0f, -1));
            if (i == 0) {
                om3 om3Var2 = om3VarArr[i];
                om3Var2.a = gq3Var;
                f = f2;
                om3Var2.d = gq3Var.i0[0].a;
                gq3Var.p3();
                np3 np3Var = gq3Var.G0;
                if (np3Var != null) {
                    beaVar = np3Var.e0;
                } else {
                    beaVar = null;
                }
                om3Var2.e = beaVar;
            } else {
                f = f2;
                if (i == 1) {
                    om3 om3Var3 = om3VarArr[i];
                    om3Var3.a = contactsActivity;
                    om3Var3.d = contactsActivity.d;
                    om3Var3.setVisibility(8);
                }
            }
            om3VarArr[i].d.setScrollingTouchSlop(1);
            om3 om3Var4 = om3VarArr[i];
            om3Var4.b = (FrameLayout) om3Var4.a.getFragmentView();
            om3 om3Var5 = om3VarArr[i];
            if (om3Var5.a.getActionBar() != null) {
                simpleActionBar = om3VarArr[i].a.getActionBar();
            } else {
                simpleActionBar = om3VarArr[i].a.getSimpleActionBar();
            }
            om3Var5.c = simpleActionBar;
            om3 om3Var6 = om3VarArr[i];
            om3Var6.addView(om3Var6.b, mgf.c(-1.0f, -1));
            cn.F2(om3VarArr[i].c);
            om3 om3Var7 = om3VarArr[i];
            om3Var7.addView(om3Var7.c, mgf.c(-2.0f, -1));
            om3VarArr[i].c.setVisibility(8);
            for (int i2 = 0; i2 < 2; i2++) {
                if (i2 == 0) {
                    uo9Var = om3VarArr[i].d;
                } else {
                    uo9Var = om3VarArr[i].e;
                }
                if (uo9Var != null) {
                    uo9Var.setClipToPadding(false);
                    uo9Var.setOnScrollListener(new im1(this, uo9Var.getOnScrollListener(), (byte) 3));
                }
            }
            i++;
            f2 = f;
        }
        float f3 = f2;
        nm3Var.addView(this.actionBar, mgf.c(-2.0f, -1));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.e;
        if (scrollSlidingTextTabStrip2 != null) {
            scrollSlidingTextTabStrip2.a(0, xo6.M0(2131753644, null), null);
            this.e.a(1, xo6.M0(2131753643, null), null);
            this.e.setVisibility(0);
            this.actionBar.setExtraHeight(cn.M(f3));
            int currentTabId = this.e.getCurrentTabId();
            if (currentTabId >= 0) {
                om3VarArr[0].f = currentTabId;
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
        arrayList.add(new p9c(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.C8));
        arrayList.add(new p9c(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.D8));
        arrayList.add(new p9c(this.e.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.E8));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.e.getSelectorDrawable()}, (o9c) null, l8c.F8));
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
        gq3 gq3Var = this.a;
        if (gq3Var != null) {
            gq3Var.onFragmentDestroy();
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
        gq3 gq3Var = this.a;
        if (gq3Var != null) {
            gq3Var.onPause();
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.onPause();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        gq3 gq3Var = this.a;
        if (gq3Var != null) {
            gq3Var.onResume();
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
            gq3 gq3Var = this.a;
            if (gq3Var != null && gq3Var.fragmentView != null) {
                gq3Var.onThemeColorsChanged();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
        try {
            ContactsActivity contactsActivity = this.b;
            if (contactsActivity != null && contactsActivity.fragmentView != null) {
                contactsActivity.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
    }

    public final void w0(TLRPC.User user) {
        if (pq7.N2(user)) {
            el.t0(xo6.M0(2131751028, null), this);
        } else {
            pq7.v1(this.currentAccount).u(user.id);
            el.t0(xo6.M0(2131743207, null), this);
        }
        finishFragment();
    }

    public final void x0(float f) {
        om3[] om3VarArr = this.f;
        this.actionBar.setTranslationY(f);
        for (int i = 0; i < om3VarArr.length; i++) {
            int i2 = (int) f;
            om3VarArr[i].d.setPinnedSectionOffsetY(i2);
            bea beaVar = om3VarArr[i].e;
            if (beaVar != null) {
                beaVar.setPinnedSectionOffsetY(i2);
            }
        }
        this.fragmentView.invalidate();
    }

    public final void y0(TLRPC.User user) {
        if (user != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = xo6.M0(2131753646, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = cn.W2(xo6.a0("AreYouSureBlockContact2", null, 2131754072, j03.m(0, user.first_name, user.last_name)));
            alertDialog$Builder.j(xo6.M0(2131753647, null), new lb2(this, user, (byte) 24));
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
            showDialog(efVar);
            TextView textView = (TextView) efVar.d(-1);
            if (textView != null) {
                n9c.X(textView, l8c.k7, null);
            }
        }
    }

    public final void z0(boolean z) {
        uo9 uo9Var;
        om3[] om3VarArr = this.f;
        for (int i = 0; i < om3VarArr.length; i++) {
            om3VarArr[i].d.I0();
            bea beaVar = om3VarArr[i].e;
            if (beaVar != null) {
                beaVar.I0();
            }
        }
        for (int i2 = 0; i2 < 2; i2++) {
            if (i2 == 0) {
                uo9Var = om3VarArr[z ? 1 : 0].d;
            } else {
                uo9Var = om3VarArr[z ? 1 : 0].e;
            }
            if (uo9Var != null) {
                uo9Var.getAdapter();
                uo9Var.setPinnedHeaderShadowDrawable(null);
                if (this.actionBar.getTranslationY() != 0.0f) {
                    ((di6) uo9Var.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
                }
            }
        }
    }
}
