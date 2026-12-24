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
public final class vi3 extends e {
    public static final si3 y = new si3((byte) 0);
    public om3 a;
    public ContactsActivity b;
    public t7 c;
    public Paint d;
    public ScrollSlidingTextTabStrip e;
    public ui3[] f;
    public AnimatorSet h;
    public boolean n;
    public boolean r;
    public boolean s;
    public int w;
    public boolean x;

    public static a e0(vi3 vi3Var) {
        return vi3Var.actionBar;
    }

    public static a f0(vi3 vi3Var) {
        return vi3Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
        hashSet.add(Integer.valueOf(p0c.X5));
        om3 om3Var = this.a;
        if (om3Var != null) {
            om3Var.addThemeColorKeys(hashSet);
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
        bi9 bi9Var;
        r6a r6aVar;
        ContactsActivity contactsActivity = this.b;
        om3 om3Var = this.a;
        ui3[] ui3VarArr = this.f;
        this.actionBar.setBackButtonImage(2131231248);
        this.actionBar.setTitle(wi6.M0(2131753673, null));
        tr5 tr5Var = this.parentLayout;
        boolean z = false;
        if (tr5Var != null && ((ActionBarLayout) tr5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f2 = 44.0f;
        this.actionBar.setExtraHeight(bm.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 12));
        this.hasOwnBackground = true;
        t7 a = this.actionBar.w().a(0, 2131232516);
        a.N();
        a.I = new y20(this, (byte) 9);
        this.c = a;
        a.setSearchFieldHint(wi6.M0(2131745426, null));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.e = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        this.actionBar.addView(this.e, n6f.e(-1, 44, 83));
        this.e.setDelegate(new mnd(this, (byte) 28));
        this.w = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        ti3 ti3Var = new ti3(this, context);
        this.fragmentView = ti3Var;
        ti3Var.setWillNotDraw(false);
        om3Var.setParentFragment(this);
        contactsActivity.setParentFragment(this);
        int i = 0;
        while (i < ui3VarArr.length) {
            ui3 ui3Var = new ui3(this, context);
            ui3VarArr[i] = ui3Var;
            ti3Var.addView(ui3Var, n6f.c(-1.0f, -1));
            if (i == 0) {
                ui3 ui3Var2 = ui3VarArr[i];
                ui3Var2.a = om3Var;
                f = f2;
                ui3Var2.d = om3Var.f0[0].a;
                om3Var.i3();
                ul3 ul3Var = om3Var.D0;
                if (ul3Var != null) {
                    r6aVar = ul3Var.b0;
                } else {
                    r6aVar = null;
                }
                ui3Var2.e = r6aVar;
            } else {
                f = f2;
                if (i == 1) {
                    ui3 ui3Var3 = ui3VarArr[i];
                    ui3Var3.a = contactsActivity;
                    ui3Var3.d = contactsActivity.d;
                    ui3Var3.setVisibility(8);
                }
            }
            ui3VarArr[i].d.setScrollingTouchSlop(1);
            ui3 ui3Var4 = ui3VarArr[i];
            ui3Var4.b = (FrameLayout) ui3Var4.a.getFragmentView();
            ui3 ui3Var5 = ui3VarArr[i];
            if (ui3Var5.a.getActionBar() != null) {
                simpleActionBar = ui3VarArr[i].a.getActionBar();
            } else {
                simpleActionBar = ui3VarArr[i].a.getSimpleActionBar();
            }
            ui3Var5.c = simpleActionBar;
            ui3 ui3Var6 = ui3VarArr[i];
            ui3Var6.addView(ui3Var6.b, n6f.c(-1.0f, -1));
            bm.F2(ui3VarArr[i].c);
            ui3 ui3Var7 = ui3VarArr[i];
            ui3Var7.addView(ui3Var7.c, n6f.c(-2.0f, -1));
            ui3VarArr[i].c.setVisibility(8);
            for (int i2 = 0; i2 < 2; i2++) {
                if (i2 == 0) {
                    bi9Var = ui3VarArr[i].d;
                } else {
                    bi9Var = ui3VarArr[i].e;
                }
                if (bi9Var != null) {
                    bi9Var.setClipToPadding(false);
                    bi9Var.setOnScrollListener(new lk1(this, bi9Var.getOnScrollListener(), (byte) 3));
                }
            }
            i++;
            f2 = f;
        }
        float f3 = f2;
        ti3Var.addView(this.actionBar, n6f.c(-2.0f, -1));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.e;
        if (scrollSlidingTextTabStrip2 != null) {
            scrollSlidingTextTabStrip2.a(0, wi6.M0(2131753676, null), null);
            this.e.a(1, wi6.M0(2131753675, null), null);
            this.e.setVisibility(0);
            this.actionBar.setExtraHeight(bm.M(f3));
            int currentTabId = this.e.getCurrentTabId();
            if (currentTabId >= 0) {
                ui3VarArr[0].f = currentTabId;
            }
            this.e.c();
        }
        s0(false);
        if (this.e.getCurrentTabId() == this.e.getFirstTabId()) {
            z = true;
        }
        this.x = z;
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.C8));
        arrayList.add(new t1c(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.D8));
        arrayList.add(new t1c(this.e.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.E8));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.e.getSelectorDrawable()}, (s1c) null, p0c.F8));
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
        om3 om3Var = this.a;
        if (om3Var != null) {
            om3Var.onFragmentDestroy();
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
        om3 om3Var = this.a;
        if (om3Var != null) {
            om3Var.onPause();
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.onPause();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        om3 om3Var = this.a;
        if (om3Var != null) {
            om3Var.onResume();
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
            om3 om3Var = this.a;
            if (om3Var != null && om3Var.fragmentView != null) {
                om3Var.onThemeColorsChanged();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        try {
            ContactsActivity contactsActivity = this.b;
            if (contactsActivity != null && contactsActivity.fragmentView != null) {
                contactsActivity.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
    }

    public final void p0(TLRPC.User user) {
        if (pk7.L2(user)) {
            dk.t0(wi6.M0(2131751061, null), this);
        } else {
            pk7.u1(this.currentAccount).u(user.id);
            dk.t0(wi6.M0(2131743238, null), this);
        }
        finishFragment();
    }

    public final void q0(float f) {
        ui3[] ui3VarArr = this.f;
        this.actionBar.setTranslationY(f);
        for (int i = 0; i < ui3VarArr.length; i++) {
            int i2 = (int) f;
            ui3VarArr[i].d.setPinnedSectionOffsetY(i2);
            r6a r6aVar = ui3VarArr[i].e;
            if (r6aVar != null) {
                r6aVar.setPinnedSectionOffsetY(i2);
            }
        }
        this.fragmentView.invalidate();
    }

    public final void r0(TLRPC.User user) {
        if (user != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = wi6.M0(2131753678, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = bm.W2(wi6.a0("AreYouSureBlockContact2", null, 2131754104, yx2.m(0, user.first_name, user.last_name)));
            alertDialog$Builder.j(wi6.M0(2131753679, null), new g92(this, user, (byte) 23));
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
            showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                r1c.X(textView, p0c.k7, null);
            }
        }
    }

    public final void s0(boolean z) {
        bi9 bi9Var;
        ui3[] ui3VarArr = this.f;
        for (int i = 0; i < ui3VarArr.length; i++) {
            ui3VarArr[i].d.I0();
            r6a r6aVar = ui3VarArr[i].e;
            if (r6aVar != null) {
                r6aVar.I0();
            }
        }
        for (int i2 = 0; i2 < 2; i2++) {
            if (i2 == 0) {
                bi9Var = ui3VarArr[z ? 1 : 0].d;
            } else {
                bi9Var = ui3VarArr[z ? 1 : 0].e;
            }
            if (bi9Var != null) {
                bi9Var.getAdapter();
                bi9Var.setPinnedHeaderShadowDrawable(null);
                if (this.actionBar.getTranslationY() != 0.0f) {
                    ((cc6) bi9Var.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
                }
            }
        }
    }
}
