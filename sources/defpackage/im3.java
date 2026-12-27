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
public final class im3 extends e {
    public static final fm3 y = new fm3((byte) 0);
    public zp3 a;
    public ContactsActivity b;
    public t7 c;
    public Paint d;
    public ScrollSlidingTextTabStrip e;
    public hm3[] f;
    public AnimatorSet h;
    public boolean n;
    public boolean r;
    public boolean s;
    public int w;
    public boolean x;

    public static a m0(im3 im3Var) {
        return im3Var.actionBar;
    }

    public static a n0(im3 im3Var) {
        return im3Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
        hashSet.add(Integer.valueOf(ord.X5));
        zp3 zp3Var = this.a;
        if (zp3Var != null) {
            zp3Var.addThemeColorKeys(hashSet);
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
        oo9 oo9Var;
        tda tdaVar;
        ContactsActivity contactsActivity = this.b;
        zp3 zp3Var = this.a;
        hm3[] hm3VarArr = this.f;
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setTitle(qo6.M0(2131753641, null));
        yw5 yw5Var = this.parentLayout;
        boolean z = false;
        if (yw5Var != null && ((ActionBarLayout) yw5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f2 = 44.0f;
        this.actionBar.setExtraHeight(an.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new sk2(this, (byte) 12));
        this.hasOwnBackground = true;
        t7 a = this.actionBar.y().a(0, 2131232517);
        a.N();
        a.L = new h40(this, (byte) 9);
        this.c = a;
        a.setSearchFieldHint(qo6.M0(2131745398, null));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.e = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        this.actionBar.addView(this.e, tzg.e(-1, 44, 83));
        this.e.setDelegate(new hk3(this, (byte) 1));
        this.w = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        gm3 gm3Var = new gm3(this, context);
        this.fragmentView = gm3Var;
        gm3Var.setWillNotDraw(false);
        zp3Var.setParentFragment(this);
        contactsActivity.setParentFragment(this);
        int i = 0;
        while (i < hm3VarArr.length) {
            hm3 hm3Var = new hm3(this, context);
            hm3VarArr[i] = hm3Var;
            gm3Var.addView(hm3Var, tzg.c(-1.0f, -1));
            if (i == 0) {
                hm3 hm3Var2 = hm3VarArr[i];
                hm3Var2.a = zp3Var;
                f = f2;
                hm3Var2.d = zp3Var.i0[0].a;
                zp3Var.p3();
                gp3 gp3Var = zp3Var.G0;
                if (gp3Var != null) {
                    tdaVar = gp3Var.e0;
                } else {
                    tdaVar = null;
                }
                hm3Var2.e = tdaVar;
            } else {
                f = f2;
                if (i == 1) {
                    hm3 hm3Var3 = hm3VarArr[i];
                    hm3Var3.a = contactsActivity;
                    hm3Var3.d = contactsActivity.d;
                    hm3Var3.setVisibility(8);
                }
            }
            hm3VarArr[i].d.setScrollingTouchSlop(1);
            hm3 hm3Var4 = hm3VarArr[i];
            hm3Var4.b = (FrameLayout) hm3Var4.a.getFragmentView();
            hm3 hm3Var5 = hm3VarArr[i];
            if (hm3Var5.a.getActionBar() != null) {
                simpleActionBar = hm3VarArr[i].a.getActionBar();
            } else {
                simpleActionBar = hm3VarArr[i].a.getSimpleActionBar();
            }
            hm3Var5.c = simpleActionBar;
            hm3 hm3Var6 = hm3VarArr[i];
            hm3Var6.addView(hm3Var6.b, tzg.c(-1.0f, -1));
            an.F2(hm3VarArr[i].c);
            hm3 hm3Var7 = hm3VarArr[i];
            hm3Var7.addView(hm3Var7.c, tzg.c(-2.0f, -1));
            hm3VarArr[i].c.setVisibility(8);
            for (int i2 = 0; i2 < 2; i2++) {
                if (i2 == 0) {
                    oo9Var = hm3VarArr[i].d;
                } else {
                    oo9Var = hm3VarArr[i].e;
                }
                if (oo9Var != null) {
                    oo9Var.setClipToPadding(false);
                    oo9Var.setOnScrollListener(new cm1(this, oo9Var.getOnScrollListener(), (byte) 3));
                }
            }
            i++;
            f2 = f;
        }
        float f3 = f2;
        gm3Var.addView(this.actionBar, tzg.c(-2.0f, -1));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.e;
        if (scrollSlidingTextTabStrip2 != null) {
            scrollSlidingTextTabStrip2.a(0, qo6.M0(2131753644, null), null);
            this.e.a(1, qo6.M0(2131753643, null), null);
            this.e.setVisibility(0);
            this.actionBar.setExtraHeight(an.M(f3));
            int currentTabId = this.e.getCurrentTabId();
            if (currentTabId >= 0) {
                hm3VarArr[0].f = currentTabId;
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
        arrayList.add(new ssd(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.C8));
        arrayList.add(new ssd(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.D8));
        arrayList.add(new ssd(this.e.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.E8));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.e.getSelectorDrawable()}, (rsd) null, ord.F8));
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
        zp3 zp3Var = this.a;
        if (zp3Var != null) {
            zp3Var.onFragmentDestroy();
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
        zp3 zp3Var = this.a;
        if (zp3Var != null) {
            zp3Var.onPause();
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.onPause();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        zp3 zp3Var = this.a;
        if (zp3Var != null) {
            zp3Var.onResume();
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
            zp3 zp3Var = this.a;
            if (zp3Var != null && zp3Var.fragmentView != null) {
                zp3Var.onThemeColorsChanged();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
        try {
            ContactsActivity contactsActivity = this.b;
            if (contactsActivity != null && contactsActivity.fragmentView != null) {
                contactsActivity.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
    }

    public final void w0(TLRPC.User user) {
        if (kq7.O2(user)) {
            dl.t0(qo6.M0(2131751028, null), this);
        } else {
            kq7.w1(this.currentAccount).u(user.id);
            dl.t0(qo6.M0(2131743210, null), this);
        }
        finishFragment();
    }

    public final void x0(float f) {
        hm3[] hm3VarArr = this.f;
        this.actionBar.setTranslationY(f);
        for (int i = 0; i < hm3VarArr.length; i++) {
            int i2 = (int) f;
            hm3VarArr[i].d.setPinnedSectionOffsetY(i2);
            tda tdaVar = hm3VarArr[i].e;
            if (tdaVar != null) {
                tdaVar.setPinnedSectionOffsetY(i2);
            }
        }
        this.fragmentView.invalidate();
    }

    public final void y0(TLRPC.User user) {
        if (user != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = qo6.M0(2131753646, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = an.X2(qo6.a0("AreYouSureBlockContact2", null, 2131754072, b03.m(0, user.first_name, user.last_name)));
            alertDialog$Builder.j(qo6.M0(2131753647, null), new eb2(this, user, (byte) 25));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            showDialog(dfVar);
            TextView textView = (TextView) dfVar.d(-1);
            if (textView != null) {
                qsd.X(textView, ord.k7, null);
            }
        }
    }

    public final void z0(boolean z) {
        oo9 oo9Var;
        hm3[] hm3VarArr = this.f;
        for (int i = 0; i < hm3VarArr.length; i++) {
            hm3VarArr[i].d.I0();
            tda tdaVar = hm3VarArr[i].e;
            if (tdaVar != null) {
                tdaVar.I0();
            }
        }
        for (int i2 = 0; i2 < 2; i2++) {
            if (i2 == 0) {
                oo9Var = hm3VarArr[z ? 1 : 0].d;
            } else {
                oo9Var = hm3VarArr[z ? 1 : 0].e;
            }
            if (oo9Var != null) {
                oo9Var.getAdapter();
                oo9Var.setPinnedHeaderShadowDrawable(null);
                if (this.actionBar.getTranslationY() != 0.0f) {
                    ((xh6) oo9Var.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
                }
            }
        }
    }
}
