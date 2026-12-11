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
public final class ki3 extends e {
    public static final hi3 y = new hi3((byte) 0);
    public am3 a;
    public ContactsActivity b;
    public t7 c;
    public Paint d;
    public ScrollSlidingTextTabStrip e;
    public ji3[] f;
    public AnimatorSet h;
    public boolean n;
    public boolean r;
    public boolean s;
    public int w;
    public boolean x;

    public static a f0(ki3 ki3Var) {
        return ki3Var.actionBar;
    }

    public static a g0(ki3 ki3Var) {
        return ki3Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
        hashSet.add(Integer.valueOf(jwb.d6));
        am3 am3Var = this.a;
        if (am3Var != null) {
            am3Var.addThemeColorKeys(hashSet);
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
        ye9 ye9Var;
        k3a k3aVar;
        ContactsActivity contactsActivity = this.b;
        am3 am3Var = this.a;
        ji3[] ji3VarArr = this.f;
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setTitle(jh6.M0(2131753673, null));
        iq5 iq5Var = this.parentLayout;
        boolean z = false;
        if (iq5Var != null && ((ActionBarLayout) iq5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f2 = 44.0f;
        this.actionBar.setExtraHeight(am.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new ii2(this, (byte) 12));
        this.hasOwnBackground = true;
        t7 a = this.actionBar.x().a(0, 2131232512);
        a.N();
        a.I = new y20(this, (byte) 9);
        this.c = a;
        a.setSearchFieldHint(jh6.M0(2131745492, null));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.e = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        this.actionBar.addView(this.e, b1f.e(-1, 44, 83));
        this.e.setDelegate(new a55(this));
        this.w = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        ii3 ii3Var = new ii3(this, context);
        this.fragmentView = ii3Var;
        ii3Var.setWillNotDraw(false);
        am3Var.setParentFragment(this);
        contactsActivity.setParentFragment(this);
        int i = 0;
        while (i < ji3VarArr.length) {
            ji3 ji3Var = new ji3(this, context);
            ji3VarArr[i] = ji3Var;
            ii3Var.addView(ji3Var, b1f.c(-1.0f, -1));
            if (i == 0) {
                ji3 ji3Var2 = ji3VarArr[i];
                ji3Var2.a = am3Var;
                f = f2;
                ji3Var2.d = am3Var.f0[0].a;
                am3Var.i3();
                hl3 hl3Var = am3Var.D0;
                if (hl3Var != null) {
                    k3aVar = hl3Var.b0;
                } else {
                    k3aVar = null;
                }
                ji3Var2.e = k3aVar;
            } else {
                f = f2;
                if (i == 1) {
                    ji3 ji3Var3 = ji3VarArr[i];
                    ji3Var3.a = contactsActivity;
                    ji3Var3.d = contactsActivity.d;
                    ji3Var3.setVisibility(8);
                }
            }
            ji3VarArr[i].d.setScrollingTouchSlop(1);
            ji3 ji3Var4 = ji3VarArr[i];
            ji3Var4.b = (FrameLayout) ji3Var4.a.getFragmentView();
            ji3 ji3Var5 = ji3VarArr[i];
            if (ji3Var5.a.getActionBar() != null) {
                simpleActionBar = ji3VarArr[i].a.getActionBar();
            } else {
                simpleActionBar = ji3VarArr[i].a.getSimpleActionBar();
            }
            ji3Var5.c = simpleActionBar;
            ji3 ji3Var6 = ji3VarArr[i];
            ji3Var6.addView(ji3Var6.b, b1f.c(-1.0f, -1));
            am.E2(ji3VarArr[i].c);
            ji3 ji3Var7 = ji3VarArr[i];
            ji3Var7.addView(ji3Var7.c, b1f.c(-2.0f, -1));
            ji3VarArr[i].c.setVisibility(8);
            for (int i2 = 0; i2 < 2; i2++) {
                if (i2 == 0) {
                    ye9Var = ji3VarArr[i].d;
                } else {
                    ye9Var = ji3VarArr[i].e;
                }
                if (ye9Var != null) {
                    ye9Var.setClipToPadding(false);
                    ye9Var.setOnScrollListener(new lk1(this, ye9Var.getOnScrollListener(), (byte) 3));
                }
            }
            i++;
            f2 = f;
        }
        float f3 = f2;
        ii3Var.addView(this.actionBar, b1f.c(-2.0f, -1));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.e;
        if (scrollSlidingTextTabStrip2 != null) {
            scrollSlidingTextTabStrip2.a(0, jh6.M0(2131753676, null), null);
            this.e.a(1, jh6.M0(2131753675, null), null);
            this.e.setVisibility(0);
            this.actionBar.setExtraHeight(am.M(f3));
            int currentTabId = this.e.getCurrentTabId();
            if (currentTabId >= 0) {
                ji3VarArr[0].f = currentTabId;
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
        arrayList.add(new jxb(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.I8));
        arrayList.add(new jxb(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.J8));
        arrayList.add(new jxb(this.e.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.K8));
        arrayList.add(new jxb((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.e.getSelectorDrawable()}, (ixb) null, jwb.L8));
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
        am3 am3Var = this.a;
        if (am3Var != null) {
            am3Var.onFragmentDestroy();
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
        am3 am3Var = this.a;
        if (am3Var != null) {
            am3Var.onPause();
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.onPause();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        am3 am3Var = this.a;
        if (am3Var != null) {
            am3Var.onResume();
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
            am3 am3Var = this.a;
            if (am3Var != null && am3Var.fragmentView != null) {
                am3Var.onThemeColorsChanged();
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
        try {
            ContactsActivity contactsActivity = this.b;
            if (contactsActivity != null && contactsActivity.fragmentView != null) {
                contactsActivity.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            lf4.g(e2, true);
        }
    }

    public final void p0(TLRPC.User user) {
        if (li7.K2(user)) {
            ck.t0(jh6.M0(2131751064, null), this);
        } else {
            li7.s1(this.currentAccount).u(user.id);
            ck.t0(jh6.M0(2131743335, null), this);
        }
        finishFragment();
    }

    public final void q0(float f) {
        ji3[] ji3VarArr = this.f;
        this.actionBar.setTranslationY(f);
        for (int i = 0; i < ji3VarArr.length; i++) {
            int i2 = (int) f;
            ji3VarArr[i].d.setPinnedSectionOffsetY(i2);
            k3a k3aVar = ji3VarArr[i].e;
            if (k3aVar != null) {
                k3aVar.setPinnedSectionOffsetY(i2);
            }
        }
        this.fragmentView.invalidate();
    }

    public final void r0(TLRPC.User user) {
        if (user != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = jh6.M0(2131753678, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = am.V2(jh6.a0("AreYouSureBlockContact2", null, 2131754104, px2.m(0, user.first_name, user.last_name)));
            alertDialog$Builder.j(jh6.M0(2131753679, null), new l92(this, user, (byte) 23));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            showDialog(ceVar);
            TextView textView = (TextView) ceVar.d(-1);
            if (textView != null) {
                hxb.X(textView, jwb.q7, null);
            }
        }
    }

    public final void s0(boolean z) {
        ye9 ye9Var;
        ji3[] ji3VarArr = this.f;
        for (int i = 0; i < ji3VarArr.length; i++) {
            ji3VarArr[i].d.G0();
            k3a k3aVar = ji3VarArr[i].e;
            if (k3aVar != null) {
                k3aVar.G0();
            }
        }
        for (int i2 = 0; i2 < 2; i2++) {
            if (i2 == 0) {
                ye9Var = ji3VarArr[z ? 1 : 0].d;
            } else {
                ye9Var = ji3VarArr[z ? 1 : 0].e;
            }
            if (ye9Var != null) {
                ye9Var.getAdapter();
                ye9Var.setPinnedHeaderShadowDrawable(null);
                if (this.actionBar.getTranslationY() != 0.0f) {
                    ((pa6) ye9Var.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
                }
            }
        }
    }
}
