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
public final class kg3 extends e {
    public static final hg3 y = new hg3((byte) 0);
    public dk3 a;
    public ContactsActivity b;
    public r7 c;
    public Paint d;
    public ScrollSlidingTextTabStrip e;
    public jg3[] f;
    public AnimatorSet h;
    public boolean n;
    public boolean r;
    public boolean s;
    public int w;
    public boolean x;

    public static a c0(kg3 kg3Var) {
        return kg3Var.actionBar;
    }

    public static a d0(kg3 kg3Var) {
        return kg3Var.actionBar;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
        hashSet.add(Integer.valueOf(pqb.d6));
        dk3 dk3Var = this.a;
        if (dk3Var != null) {
            dk3Var.addThemeColorKeys(hashSet);
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.addThemeColorKeys(hashSet);
        }
    }

    @Override
    public final View createView(Context context) {
        float f;
        l99 l99Var;
        ry9 ry9Var;
        ContactsActivity contactsActivity = this.b;
        dk3 dk3Var = this.a;
        jg3[] jg3VarArr = this.f;
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setTitle(sc6.M0(2131753672, null));
        vl5 vl5Var = this.parentLayout;
        boolean z = false;
        if (vl5Var != null && ((ActionBarLayout) vl5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        float f2 = 44.0f;
        this.actionBar.setExtraHeight(gl.M(44.0f));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setClipContent(true);
        this.actionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 12));
        this.hasOwnBackground = true;
        r7 a = this.actionBar.u().a(0, 2131232505);
        a.N();
        a.I = new q10(this, (byte) 9);
        this.c = a;
        a.setSearchFieldHint(sc6.M0(2131745556, null));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(context, null);
        this.e = scrollSlidingTextTabStrip;
        scrollSlidingTextTabStrip.setUseSameWidth(true);
        this.actionBar.addView(this.e, que.e(-1, 44, 83));
        this.e.setDelegate(new wbd(this, (byte) 29));
        this.w = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        ig3 ig3Var = new ig3(this, context);
        this.fragmentView = ig3Var;
        ig3Var.setWillNotDraw(false);
        dk3Var.setParentFragment(this);
        contactsActivity.setParentFragment(this);
        int i = 0;
        while (i < jg3VarArr.length) {
            jg3 jg3Var = new jg3(this, context);
            jg3VarArr[i] = jg3Var;
            ig3Var.addView(jg3Var, que.c(-1.0f, -1));
            if (i == 0) {
                jg3 jg3Var2 = jg3VarArr[i];
                jg3Var2.a = dk3Var;
                f = f2;
                jg3Var2.d = dk3Var.f0[0].a;
                dk3Var.h3();
                kj3 kj3Var = dk3Var.D0;
                if (kj3Var != null) {
                    ry9Var = kj3Var.b0;
                } else {
                    ry9Var = null;
                }
                jg3Var2.e = ry9Var;
            } else {
                f = f2;
                if (i == 1) {
                    jg3 jg3Var3 = jg3VarArr[i];
                    jg3Var3.a = contactsActivity;
                    jg3Var3.d = contactsActivity.d;
                    jg3Var3.setVisibility(8);
                }
            }
            jg3VarArr[i].d.setScrollingTouchSlop(1);
            jg3 jg3Var4 = jg3VarArr[i];
            jg3Var4.b = (FrameLayout) jg3Var4.a.getFragmentView();
            jg3 jg3Var5 = jg3VarArr[i];
            jg3Var5.c = jg3Var5.a.getActionBar();
            jg3 jg3Var6 = jg3VarArr[i];
            jg3Var6.addView(jg3Var6.b, que.c(-1.0f, -1));
            gl.C2(jg3VarArr[i].c);
            jg3 jg3Var7 = jg3VarArr[i];
            jg3Var7.addView(jg3Var7.c, que.c(-2.0f, -1));
            jg3VarArr[i].c.setVisibility(8);
            for (int i2 = 0; i2 < 2; i2++) {
                if (i2 == 0) {
                    l99Var = jg3VarArr[i].d;
                } else {
                    l99Var = jg3VarArr[i].e;
                }
                if (l99Var != null) {
                    l99Var.setClipToPadding(false);
                    l99Var.setOnScrollListener(new dj1(this, l99Var.getOnScrollListener(), (byte) 3));
                }
            }
            i++;
            f2 = f;
        }
        float f3 = f2;
        ig3Var.addView(this.actionBar, que.c(-2.0f, -1));
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip2 = this.e;
        if (scrollSlidingTextTabStrip2 != null) {
            scrollSlidingTextTabStrip2.a(0, sc6.M0(2131753675, null), null);
            this.e.a(1, sc6.M0(2131753674, null), null);
            this.e.setVisibility(0);
            this.actionBar.setExtraHeight(gl.M(f3));
            int currentTabId = this.e.getCurrentTabId();
            if (currentTabId >= 0) {
                jg3VarArr[0].f = currentTabId;
            }
            this.e.c();
        }
        p0(false);
        if (this.e.getCurrentTabId() == this.e.getFirstTabId()) {
            z = true;
        }
        this.x = z;
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.I8));
        arrayList.add(new prb(this.e.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.J8));
        arrayList.add(new prb(this.e.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.K8));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, new Drawable[]{this.e.getSelectorDrawable()}, (orb) null, pqb.L8));
        arrayList.addAll(this.a.getThemeDescriptions());
        arrayList.addAll(this.b.getThemeDescriptions());
        return arrayList;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return this.x;
    }

    public final void m0(TLRPC.User user) {
        if (ce7.K2(user)) {
            ij.t0(sc6.M0(2131751062, null), this);
        } else {
            ce7.s1(this.currentAccount).u(user.id);
            ij.t0(sc6.M0(2131743408, null), this);
        }
        finishFragment();
    }

    public final void n0(float f) {
        jg3[] jg3VarArr = this.f;
        this.actionBar.setTranslationY(f);
        for (int i = 0; i < jg3VarArr.length; i++) {
            int i2 = (int) f;
            jg3VarArr[i].d.setPinnedSectionOffsetY(i2);
            ry9 ry9Var = jg3VarArr[i].e;
            if (ry9Var != null) {
                ry9Var.setPinnedSectionOffsetY(i2);
            }
        }
        this.fragmentView.invalidate();
    }

    public final void o0(TLRPC.User user) {
        if (user != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = sc6.M0(2131753677, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = gl.T2(sc6.a0("AreYouSureBlockContact2", null, 2131754104, uv2.m(0, user.first_name, user.last_name)));
            alertDialog$Builder.j(sc6.M0(2131753678, null), new w72(this, user, (byte) 23));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            showDialog(hdVar);
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                nrb.X(textView, pqb.q7, null);
            }
        }
    }

    @Override
    public final void onFragmentDestroy() {
        dk3 dk3Var = this.a;
        if (dk3Var != null) {
            dk3Var.onFragmentDestroy();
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
        dk3 dk3Var = this.a;
        if (dk3Var != null) {
            dk3Var.onPause();
        }
        ContactsActivity contactsActivity = this.b;
        if (contactsActivity != null) {
            contactsActivity.onPause();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        dk3 dk3Var = this.a;
        if (dk3Var != null) {
            dk3Var.onResume();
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
            dk3 dk3Var = this.a;
            if (dk3Var != null && dk3Var.fragmentView != null) {
                dk3Var.onThemeColorsChanged();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
        try {
            ContactsActivity contactsActivity = this.b;
            if (contactsActivity != null && contactsActivity.fragmentView != null) {
                contactsActivity.onThemeColorsChanged();
            }
        } catch (Exception e2) {
            yc4.g(e2, true);
        }
    }

    public final void p0(boolean z) {
        l99 l99Var;
        jg3[] jg3VarArr = this.f;
        for (int i = 0; i < jg3VarArr.length; i++) {
            jg3VarArr[i].d.F0();
            ry9 ry9Var = jg3VarArr[i].e;
            if (ry9Var != null) {
                ry9Var.F0();
            }
        }
        for (int i2 = 0; i2 < 2; i2++) {
            if (i2 == 0) {
                l99Var = jg3VarArr[z ? 1 : 0].d;
            } else {
                l99Var = jg3VarArr[z ? 1 : 0].e;
            }
            if (l99Var != null) {
                l99Var.getAdapter();
                l99Var.setPinnedHeaderShadowDrawable(null);
                if (this.actionBar.getTranslationY() != 0.0f) {
                    ((a66) l99Var.getLayoutManager()).g1(0, (int) this.actionBar.getTranslationY());
                }
            }
        }
    }
}
