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
public final class li3 extends e {
    public static final ii3 y = new ii3((byte) 0);
    public bm3 a;
    public ContactsActivity b;
    public t7 c;
    public Paint d;
    public ScrollSlidingTextTabStrip e;
    public ki3[] f;
    public AnimatorSet h;
    public boolean n;
    public boolean r;
    public boolean s;
    public int w;
    public boolean x;

    public static a e0(li3 li3Var) {
        return li3Var.actionBar;
    }

    public static a f0(li3 li3Var) {
        return li3Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
        hashSet.add(Integer.valueOf(nwb.d6));
        bm3 bm3Var = this.a;
        if (bm3Var != null) {
            bm3Var.addThemeColorKeys(hashSet);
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
        hf9 hf9Var;
        t3a t3aVar;
        ContactsActivity contactsActivity = this.b;
        bm3 bm3Var = this.a;
        ki3[] ki3VarArr = this.f;
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setTitle(kh6.M0(2131753672, null));
        jq5 jq5Var = this.parentLayout;
        boolean z = false;
        if (jq5Var != null && ((ActionBarLayout) jq5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f2 = 44.0f;
        this.actionBar.setExtraHeight(bm.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new op2(this, (byte) 11));
        this.hasOwnBackground = true;
        t7 a = this.actionBar.x().a(0, 2131232512);
        a.N();
        a.I = new z20(this, (byte) 9);
        this.c = a;
        a.setSearchFieldHint(kh6.M0(2131745500, null));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.e = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        this.actionBar.addView(this.e, k1f.e(-1, 44, 83));
        this.e.setDelegate(new xu9(this, (byte) 25));
        this.w = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        ji3 ji3Var = new ji3(this, context);
        this.fragmentView = ji3Var;
        ji3Var.setWillNotDraw(false);
        bm3Var.setParentFragment(this);
        contactsActivity.setParentFragment(this);
        int i = 0;
        while (i < ki3VarArr.length) {
            ki3 ki3Var = new ki3(this, context);
            ki3VarArr[i] = ki3Var;
            ji3Var.addView(ki3Var, k1f.c(-1.0f, -1));
            if (i == 0) {
                ki3 ki3Var2 = ki3VarArr[i];
                ki3Var2.a = bm3Var;
                f = f2;
                ki3Var2.d = bm3Var.f0[0].a;
                bm3Var.h3();
                il3 il3Var = bm3Var.D0;
                if (il3Var != null) {
                    t3aVar = il3Var.b0;
                } else {
                    t3aVar = null;
                }
                ki3Var2.e = t3aVar;
            } else {
                f = f2;
                if (i == 1) {
                    ki3 ki3Var3 = ki3VarArr[i];
                    ki3Var3.a = contactsActivity;
                    ki3Var3.d = contactsActivity.d;
                    ki3Var3.setVisibility(8);
                }
            }
            ki3VarArr[i].d.setScrollingTouchSlop(1);
            ki3 ki3Var4 = ki3VarArr[i];
            ki3Var4.b = (FrameLayout) ki3Var4.a.getFragmentView();
            ki3 ki3Var5 = ki3VarArr[i];
            if (ki3Var5.a.getActionBar() != null) {
                simpleActionBar = ki3VarArr[i].a.getActionBar();
            } else {
                simpleActionBar = ki3VarArr[i].a.getSimpleActionBar();
            }
            ki3Var5.c = simpleActionBar;
            ki3 ki3Var6 = ki3VarArr[i];
            ki3Var6.addView(ki3Var6.b, k1f.c(-1.0f, -1));
            bm.E2(ki3VarArr[i].c);
            ki3 ki3Var7 = ki3VarArr[i];
            ki3Var7.addView(ki3Var7.c, k1f.c(-2.0f, -1));
            ki3VarArr[i].c.setVisibility(8);
            for (int i2 = 0; i2 < 2; i2++) {
                if (i2 == 0) {
                    hf9Var = ki3VarArr[i].d;
                } else {
                    hf9Var = ki3VarArr[i].e;
                }
                if (hf9Var != null) {
                    hf9Var.setClipToPadding(false);
                    hf9Var.setOnScrollListener(new ok1(this, hf9Var.getOnScrollListener(), (byte) 3));
                }
            }
            i++;
            f2 = f;
        }
        float f3 = f2;
        ji3Var.addView(this.actionBar, k1f.c(-2.0f, -1));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.e;
        if (scrollSlidingTextTabStrip2 != null) {
            scrollSlidingTextTabStrip2.a(0, kh6.M0(2131753675, null), null);
            this.e.a(1, kh6.M0(2131753674, null), null);
            this.e.setVisibility(0);
            this.actionBar.setExtraHeight(bm.M(f3));
            int currentTabId = this.e.getCurrentTabId();
            if (currentTabId >= 0) {
                ki3VarArr[0].f = currentTabId;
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
        arrayList.add(new nxb(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.I8));
        arrayList.add(new nxb(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.J8));
        arrayList.add(new nxb(this.e.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.K8));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.e.getSelectorDrawable()}, (mxb) null, nwb.L8));
        arrayList.addAll(this.a.getThemeDescriptions());
        arrayList.addAll(this.b.getThemeDescriptions());
        return arrayList;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return this.x;
    }

    public final void o0(TLRPC.User user) {
        if (xi7.K2(user)) {
            dk.t0(kh6.M0(2131751063, null), this);
        } else {
            xi7.s1(this.currentAccount).u(user.id);
            dk.t0(kh6.M0(2131743349, null), this);
        }
        finishFragment();
    }

    @Override
    public final void onFragmentDestroy() {
        bm3 bm3Var = this.a;
        if (bm3Var != null) {
            bm3Var.onFragmentDestroy();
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
        bm3 bm3Var = this.a;
        if (bm3Var != null) {
            bm3Var.onPause();
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.onPause();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        bm3 bm3Var = this.a;
        if (bm3Var != null) {
            bm3Var.onResume();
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
            bm3 bm3Var = this.a;
            if (bm3Var != null && bm3Var.fragmentView != null) {
                bm3Var.onThemeColorsChanged();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
        try {
            ContactsActivity contactsActivity = this.b;
            if (contactsActivity != null && contactsActivity.fragmentView != null) {
                contactsActivity.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            mf4.g(e2, true);
        }
    }

    public final void p0(float f) {
        ki3[] ki3VarArr = this.f;
        this.actionBar.setTranslationY(f);
        for (int i = 0; i < ki3VarArr.length; i++) {
            int i2 = (int) f;
            ki3VarArr[i].d.setPinnedSectionOffsetY(i2);
            t3a t3aVar = ki3VarArr[i].e;
            if (t3aVar != null) {
                t3aVar.setPinnedSectionOffsetY(i2);
            }
        }
        this.fragmentView.invalidate();
    }

    public final void q0(TLRPC.User user) {
        if (user != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = kh6.M0(2131753677, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = bm.V2(kh6.a0("AreYouSureBlockContact2", null, 2131754104, sx2.m(0, user.first_name, user.last_name)));
            alertDialog$Builder.j(kh6.M0(2131753678, null), new n92(this, user, (byte) 23));
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                lxb.X(textView, nwb.q7, null);
            }
        }
    }

    public final void r0(boolean z) {
        hf9 hf9Var;
        ki3[] ki3VarArr = this.f;
        for (int i = 0; i < ki3VarArr.length; i++) {
            ki3VarArr[i].d.G0();
            t3a t3aVar = ki3VarArr[i].e;
            if (t3aVar != null) {
                t3aVar.G0();
            }
        }
        for (int i2 = 0; i2 < 2; i2++) {
            if (i2 == 0) {
                hf9Var = ki3VarArr[z ? 1 : 0].d;
            } else {
                hf9Var = ki3VarArr[z ? 1 : 0].e;
            }
            if (hf9Var != null) {
                hf9Var.getAdapter();
                hf9Var.setPinnedHeaderShadowDrawable(null);
                if (this.actionBar.getTranslationY() != 0.0f) {
                    ((ra6) hf9Var.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
                }
            }
        }
    }
}
