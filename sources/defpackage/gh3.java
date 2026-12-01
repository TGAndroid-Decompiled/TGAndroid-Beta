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
public final class gh3 extends e {
    public static final dh3 y = new dh3((byte) 0);
    public yk3 a;
    public ContactsActivity b;
    public r7 c;
    public Paint d;
    public ScrollSlidingTextTabStrip e;
    public fh3[] f;
    public AnimatorSet h;
    public boolean n;
    public boolean r;
    public boolean s;
    public int w;
    public boolean x;

    public static a e0(gh3 gh3Var) {
        return gh3Var.actionBar;
    }

    public static a f0(gh3 gh3Var) {
        return gh3Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.s8));
        hashSet.add(Integer.valueOf(etb.d6));
        yk3 yk3Var = this.a;
        if (yk3Var != null) {
            yk3Var.addThemeColorKeys(hashSet);
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.addThemeColorKeys(hashSet);
        }
    }

    @Override
    public final View createView(Context context) {
        float f;
        ub9 ub9Var;
        c1a c1aVar;
        ContactsActivity contactsActivity = this.b;
        yk3 yk3Var = this.a;
        fh3[] fh3VarArr = this.f;
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setTitle(ue6.M0(2131753672, null));
        wn5 wn5Var = this.parentLayout;
        boolean z = false;
        if (wn5Var != null && ((ActionBarLayout) wn5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f2 = 44.0f;
        this.actionBar.setExtraHeight(gl.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 11));
        this.hasOwnBackground = true;
        r7 a = this.actionBar.x().a(0, 2131232506);
        a.N();
        a.I = new b20(this, (byte) 9);
        this.c = a;
        a.setSearchFieldHint(ue6.M0(2131745554, null));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.e = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        this.actionBar.addView(this.e, vxe.e(-1, 44, 83));
        this.e.setDelegate(new l25(this));
        this.w = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        eh3 eh3Var = new eh3(this, context);
        this.fragmentView = eh3Var;
        eh3Var.setWillNotDraw(false);
        yk3Var.setParentFragment(this);
        contactsActivity.setParentFragment(this);
        int i = 0;
        while (i < fh3VarArr.length) {
            fh3 fh3Var = new fh3(this, context);
            fh3VarArr[i] = fh3Var;
            eh3Var.addView(fh3Var, vxe.c(-1.0f, -1));
            if (i == 0) {
                fh3 fh3Var2 = fh3VarArr[i];
                fh3Var2.a = yk3Var;
                f = f2;
                fh3Var2.d = yk3Var.f0[0].a;
                yk3Var.i3();
                fk3 fk3Var = yk3Var.D0;
                if (fk3Var != null) {
                    c1aVar = fk3Var.b0;
                } else {
                    c1aVar = null;
                }
                fh3Var2.e = c1aVar;
            } else {
                f = f2;
                if (i == 1) {
                    fh3 fh3Var3 = fh3VarArr[i];
                    fh3Var3.a = contactsActivity;
                    fh3Var3.d = contactsActivity.d;
                    fh3Var3.setVisibility(8);
                }
            }
            fh3VarArr[i].d.setScrollingTouchSlop(1);
            fh3 fh3Var4 = fh3VarArr[i];
            fh3Var4.b = (FrameLayout) fh3Var4.a.getFragmentView();
            fh3 fh3Var5 = fh3VarArr[i];
            fh3Var5.c = fh3Var5.a.getActionBar();
            fh3 fh3Var6 = fh3VarArr[i];
            fh3Var6.addView(fh3Var6.b, vxe.c(-1.0f, -1));
            gl.C2(fh3VarArr[i].c);
            fh3 fh3Var7 = fh3VarArr[i];
            fh3Var7.addView(fh3Var7.c, vxe.c(-2.0f, -1));
            fh3VarArr[i].c.setVisibility(8);
            for (int i2 = 0; i2 < 2; i2++) {
                if (i2 == 0) {
                    ub9Var = fh3VarArr[i].d;
                } else {
                    ub9Var = fh3VarArr[i].e;
                }
                if (ub9Var != null) {
                    ub9Var.setClipToPadding(false);
                    ub9Var.setOnScrollListener(new pj1(this, ub9Var.getOnScrollListener(), (byte) 3));
                }
            }
            i++;
            f2 = f;
        }
        float f3 = f2;
        eh3Var.addView(this.actionBar, vxe.c(-2.0f, -1));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.e;
        if (scrollSlidingTextTabStrip2 != null) {
            scrollSlidingTextTabStrip2.a(0, ue6.M0(2131753675, null), null);
            this.e.a(1, ue6.M0(2131753674, null), null);
            this.e.setVisibility(0);
            this.actionBar.setExtraHeight(gl.M(f3));
            int currentTabId = this.e.getCurrentTabId();
            if (currentTabId >= 0) {
                fh3VarArr[0].f = currentTabId;
            }
            this.e.c();
        }
        r0(false);
        if (this.e.getCurrentTabId() == this.e.getFirstTabId()) {
            z = true;
        }
        this.x = z;
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eub(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.I8));
        arrayList.add(new eub(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.J8));
        arrayList.add(new eub(this.e.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.K8));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.e.getSelectorDrawable()}, (dub) null, etb.L8));
        arrayList.addAll(this.a.getThemeDescriptions());
        arrayList.addAll(this.b.getThemeDescriptions());
        return arrayList;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return this.x;
    }

    public final void o0(TLRPC.User user) {
        if (fg7.K2(user)) {
            ij.t0(ue6.M0(2131751062, null), this);
        } else {
            fg7.s1(this.currentAccount).u(user.id);
            ij.t0(ue6.M0(2131743406, null), this);
        }
        finishFragment();
    }

    @Override
    public final void onFragmentDestroy() {
        yk3 yk3Var = this.a;
        if (yk3Var != null) {
            yk3Var.onFragmentDestroy();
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
        yk3 yk3Var = this.a;
        if (yk3Var != null) {
            yk3Var.onPause();
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.onPause();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        yk3 yk3Var = this.a;
        if (yk3Var != null) {
            yk3Var.onResume();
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
            yk3 yk3Var = this.a;
            if (yk3Var != null && yk3Var.fragmentView != null) {
                yk3Var.onThemeColorsChanged();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
        try {
            ContactsActivity contactsActivity = this.b;
            if (contactsActivity != null && contactsActivity.fragmentView != null) {
                contactsActivity.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            zd4.g(e2, true);
        }
    }

    public final void p0(float f) {
        fh3[] fh3VarArr = this.f;
        this.actionBar.setTranslationY(f);
        for (int i = 0; i < fh3VarArr.length; i++) {
            int i2 = (int) f;
            fh3VarArr[i].d.setPinnedSectionOffsetY(i2);
            c1a c1aVar = fh3VarArr[i].e;
            if (c1aVar != null) {
                c1aVar.setPinnedSectionOffsetY(i2);
            }
        }
        this.fragmentView.invalidate();
    }

    public final void q0(TLRPC.User user) {
        if (user != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ue6.M0(2131753677, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = gl.T2(ue6.a0("AreYouSureBlockContact2", null, 2131754104, pw2.m(0, user.first_name, user.last_name)));
            alertDialog$Builder.j(ue6.M0(2131753678, null), new r82(this, user, (byte) 23));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            showDialog(hdVar);
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                cub.X(textView, etb.q7, null);
            }
        }
    }

    public final void r0(boolean z) {
        ub9 ub9Var;
        fh3[] fh3VarArr = this.f;
        for (int i = 0; i < fh3VarArr.length; i++) {
            fh3VarArr[i].d.G0();
            c1a c1aVar = fh3VarArr[i].e;
            if (c1aVar != null) {
                c1aVar.G0();
            }
        }
        for (int i2 = 0; i2 < 2; i2++) {
            if (i2 == 0) {
                ub9Var = fh3VarArr[z ? 1 : 0].d;
            } else {
                ub9Var = fh3VarArr[z ? 1 : 0].e;
            }
            if (ub9Var != null) {
                ub9Var.getAdapter();
                ub9Var.setPinnedHeaderShadowDrawable(null);
                if (this.actionBar.getTranslationY() != 0.0f) {
                    ((a86) ub9Var.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
                }
            }
        }
    }
}
