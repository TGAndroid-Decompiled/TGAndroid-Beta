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
public final class fi3 extends e {
    public static final ci3 y = new ci3((byte) 0);
    public xl3 a;
    public ContactsActivity b;
    public t7 c;
    public Paint d;
    public ScrollSlidingTextTabStrip e;
    public ei3[] f;
    public AnimatorSet h;
    public boolean n;
    public boolean r;
    public boolean s;
    public int w;
    public boolean x;

    public static a e0(fi3 fi3Var) {
        return fi3Var.actionBar;
    }

    public static a f0(fi3 fi3Var) {
        return fi3Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
        hashSet.add(Integer.valueOf(svb.d6));
        xl3 xl3Var = this.a;
        if (xl3Var != null) {
            xl3Var.addThemeColorKeys(hashSet);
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
        ce9 ce9Var;
        j3a j3aVar;
        ContactsActivity contactsActivity = this.b;
        xl3 xl3Var = this.a;
        ei3[] ei3VarArr = this.f;
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setTitle(fg6.M0(2131753672, null));
        fp5 fp5Var = this.parentLayout;
        boolean z = false;
        if (fp5Var != null && ((ActionBarLayout) fp5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f2 = 44.0f;
        this.actionBar.setExtraHeight(ul.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new jp2(this, (byte) 11));
        this.hasOwnBackground = true;
        t7 a = this.actionBar.x().a(0, 2131232510);
        a.N();
        a.I = new u20(this, (byte) 9);
        this.c = a;
        a.setSearchFieldHint(fg6.M0(2131745509, null));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.e = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        this.actionBar.addView(this.e, n0f.e(-1, 44, 83));
        this.e.setDelegate(new bu9(this, (byte) 23));
        this.w = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        di3 di3Var = new di3(this, context);
        this.fragmentView = di3Var;
        di3Var.setWillNotDraw(false);
        xl3Var.setParentFragment(this);
        contactsActivity.setParentFragment(this);
        int i = 0;
        while (i < ei3VarArr.length) {
            ei3 ei3Var = new ei3(this, context);
            ei3VarArr[i] = ei3Var;
            di3Var.addView(ei3Var, n0f.c(-1.0f, -1));
            if (i == 0) {
                ei3 ei3Var2 = ei3VarArr[i];
                ei3Var2.a = xl3Var;
                f = f2;
                ei3Var2.d = xl3Var.f0[0].a;
                xl3Var.h3();
                el3 el3Var = xl3Var.D0;
                if (el3Var != null) {
                    j3aVar = el3Var.b0;
                } else {
                    j3aVar = null;
                }
                ei3Var2.e = j3aVar;
            } else {
                f = f2;
                if (i == 1) {
                    ei3 ei3Var3 = ei3VarArr[i];
                    ei3Var3.a = contactsActivity;
                    ei3Var3.d = contactsActivity.d;
                    ei3Var3.setVisibility(8);
                }
            }
            ei3VarArr[i].d.setScrollingTouchSlop(1);
            ei3 ei3Var4 = ei3VarArr[i];
            ei3Var4.b = (FrameLayout) ei3Var4.a.getFragmentView();
            ei3 ei3Var5 = ei3VarArr[i];
            if (ei3Var5.a.getActionBar() != null) {
                simpleActionBar = ei3VarArr[i].a.getActionBar();
            } else {
                simpleActionBar = ei3VarArr[i].a.getSimpleActionBar();
            }
            ei3Var5.c = simpleActionBar;
            ei3 ei3Var6 = ei3VarArr[i];
            ei3Var6.addView(ei3Var6.b, n0f.c(-1.0f, -1));
            ul.D2(ei3VarArr[i].c);
            ei3 ei3Var7 = ei3VarArr[i];
            ei3Var7.addView(ei3Var7.c, n0f.c(-2.0f, -1));
            ei3VarArr[i].c.setVisibility(8);
            for (int i2 = 0; i2 < 2; i2++) {
                if (i2 == 0) {
                    ce9Var = ei3VarArr[i].d;
                } else {
                    ce9Var = ei3VarArr[i].e;
                }
                if (ce9Var != null) {
                    ce9Var.setClipToPadding(false);
                    ce9Var.setOnScrollListener(new ik1(this, ce9Var.getOnScrollListener(), (byte) 3));
                }
            }
            i++;
            f2 = f;
        }
        float f3 = f2;
        di3Var.addView(this.actionBar, n0f.c(-2.0f, -1));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.e;
        if (scrollSlidingTextTabStrip2 != null) {
            scrollSlidingTextTabStrip2.a(0, fg6.M0(2131753675, null), null);
            this.e.a(1, fg6.M0(2131753674, null), null);
            this.e.setVisibility(0);
            this.actionBar.setExtraHeight(ul.M(f3));
            int currentTabId = this.e.getCurrentTabId();
            if (currentTabId >= 0) {
                ei3VarArr[0].f = currentTabId;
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
        arrayList.add(new swb(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.I8));
        arrayList.add(new swb(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.J8));
        arrayList.add(new swb(this.e.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.K8));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.e.getSelectorDrawable()}, (rwb) null, svb.L8));
        arrayList.addAll(this.a.getThemeDescriptions());
        arrayList.addAll(this.b.getThemeDescriptions());
        return arrayList;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return this.x;
    }

    public final void o0(TLRPC.User user) {
        if (qh7.K2(user)) {
            xj.t0(fg6.M0(2131751063, null), this);
        } else {
            qh7.s1(this.currentAccount).u(user.id);
            xj.t0(fg6.M0(2131743358, null), this);
        }
        finishFragment();
    }

    @Override
    public final void onFragmentDestroy() {
        xl3 xl3Var = this.a;
        if (xl3Var != null) {
            xl3Var.onFragmentDestroy();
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
        xl3 xl3Var = this.a;
        if (xl3Var != null) {
            xl3Var.onPause();
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.onPause();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        xl3 xl3Var = this.a;
        if (xl3Var != null) {
            xl3Var.onResume();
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
            xl3 xl3Var = this.a;
            if (xl3Var != null && xl3Var.fragmentView != null) {
                xl3Var.onThemeColorsChanged();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
        try {
            ContactsActivity contactsActivity = this.b;
            if (contactsActivity != null && contactsActivity.fragmentView != null) {
                contactsActivity.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            if4.g(e2, true);
        }
    }

    public final void p0(float f) {
        ei3[] ei3VarArr = this.f;
        this.actionBar.setTranslationY(f);
        for (int i = 0; i < ei3VarArr.length; i++) {
            int i2 = (int) f;
            ei3VarArr[i].d.setPinnedSectionOffsetY(i2);
            j3a j3aVar = ei3VarArr[i].e;
            if (j3aVar != null) {
                j3aVar.setPinnedSectionOffsetY(i2);
            }
        }
        this.fragmentView.invalidate();
    }

    public final void q0(TLRPC.User user) {
        if (user != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = fg6.M0(2131753677, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = ul.U2(fg6.a0("AreYouSureBlockContact2", null, 2131754104, nx2.m(0, user.first_name, user.last_name)));
            alertDialog$Builder.j(fg6.M0(2131753678, null), new j92(this, user, (byte) 23));
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            showDialog(wdVar);
            TextView textView = (TextView) wdVar.f(-1);
            if (textView != null) {
                qwb.X(textView, svb.q7, null);
            }
        }
    }

    public final void r0(boolean z) {
        ce9 ce9Var;
        ei3[] ei3VarArr = this.f;
        for (int i = 0; i < ei3VarArr.length; i++) {
            ei3VarArr[i].d.G0();
            j3a j3aVar = ei3VarArr[i].e;
            if (j3aVar != null) {
                j3aVar.G0();
            }
        }
        for (int i2 = 0; i2 < 2; i2++) {
            if (i2 == 0) {
                ce9Var = ei3VarArr[z ? 1 : 0].d;
            } else {
                ce9Var = ei3VarArr[z ? 1 : 0].e;
            }
            if (ce9Var != null) {
                ce9Var.getAdapter();
                ce9Var.setPinnedHeaderShadowDrawable(null);
                if (this.actionBar.getTranslationY() != 0.0f) {
                    ((l96) ce9Var.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
                }
            }
        }
    }
}
