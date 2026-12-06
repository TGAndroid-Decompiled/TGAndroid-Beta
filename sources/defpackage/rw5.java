package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class rw5 extends e implements ut7, View.OnClickListener, wa4, w9d {
    public final HashMap E;
    public final ArrayList F;
    public ih5 G;
    public int H;
    public int I;
    public int J;
    public final xa4 a;
    public ct4 b;
    public hta c;
    public pw5 d;
    public ScrollView e;
    public qw5 f;
    public ce9 h;
    public l96 n;
    public pab r;
    public ow5 s;
    public ArrayList w;
    public int x;
    public boolean y;

    public rw5() {
        super(null);
        this.a = new xa4(3, this, n63.h, 350L, 0.0f);
        this.E = new HashMap();
        this.F = new ArrayList();
    }

    public static ata Z(rw5 rw5Var) {
        return rw5Var.simpleActionBar;
    }

    public static ata a0(rw5 rw5Var) {
        return rw5Var.simpleActionBar;
    }

    @Override
    public final View S() {
        return this.fragmentView;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.Qi));
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.y6));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.Pi));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.i6));
    }

    public final void b0() {
        int i;
        if (this.h == null) {
            return;
        }
        float f = this.a.f;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (f > 0.0f) {
            i = ul.M(4.0f) + ((int) f);
        } else {
            i = 0;
        }
        hh0.i(this.h, this.H, this.I, currentActionBarHeight + i, 0);
        this.r.setPadding(0, a.getCurrentActionBarHeight() + this.H, 0, this.I);
    }

    public final void c0() {
        this.y = false;
        ow5 ow5Var = this.s;
        if (ow5Var.h) {
            ow5Var.h = false;
            ow5Var.f();
        }
        this.s.E(null);
        this.h.setFastScrollVisible(true);
        this.h.setVerticalScrollBarEnabled(false);
        this.r.e(false, true);
        this.r.setStickerType(0);
        this.r.d.setText(fg6.M0(2131747902, null));
        this.r.e.setText("");
    }

    @Override
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        int i2 = 0;
        this.y = false;
        this.F.clear();
        this.E.clear();
        this.G = null;
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(fg6.M0(2131748898, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new mw5(this, (byte) 0));
        hta a = this.simpleActionBar.D().a(1, 2131232510);
        this.c = a;
        a.setContentDescription(fg6.M0(2131745509, null));
        hta htaVar = this.c;
        htaVar.N();
        htaVar.E0 = new u20(this, (byte) 13);
        this.c.setSearchFieldHint(fg6.M0(2131745509, null));
        ld ldVar = new ld((byte) 28, context, this);
        this.fragmentView = ldVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        qw5 qw5Var = new qw5(this, context);
        this.f = qw5Var;
        this.e.addView(qw5Var, n0f.c(-2.0f, -1));
        this.d = new pw5(this, context);
        wn4 wn4Var = new wn4(context, null);
        wn4Var.setViewType(6);
        wn4Var.x = false;
        pab pabVar = new pab(context, wn4Var, 0, null);
        this.r = pabVar;
        pabVar.addView(wn4Var, 0);
        this.r.setAnimateLayoutChange(true);
        this.r.d.setText(fg6.M0(2131747902, null));
        this.r.e.setText("");
        this.r.e(nx2.r(this.currentAccount).y(), true);
        this.n = new l96(1, false);
        this.s = new ow5(this, context);
        ce9 ce9Var = new ce9(context, null);
        this.h = ce9Var;
        ce9Var.y1();
        this.h.setSectionsDrawBackground(true);
        this.h.setEmptyView(this.r);
        this.h.setAdapter(this.s);
        this.h.setLayoutManager(this.n);
        this.h.setVerticalScrollBarEnabled(false);
        ce9 ce9Var2 = this.h;
        if (!fg6.a0) {
            i = 2;
        }
        ce9Var2.setVerticalScrollbarPosition(i);
        ldVar.addView(this.h, n0f.c(-1.0f, -1));
        ldVar.addView(this.r);
        this.h.setOnItemClickListener(new hk4(this, (byte) 6));
        this.h.setOnScrollListener(new lq2(this, (byte) 22));
        je0 je0Var = new je0(false);
        je0Var.l = (short) 180;
        je0Var.invalidateSelf();
        ct4 ct4Var = new ct4(this.resourceProvider, context, false);
        this.b = ct4Var;
        ct4Var.c.setImageDrawable(je0Var);
        this.b.e(false, false);
        this.b.setContentDescription(fg6.M0(2131747929, null));
        this.b.setOnClickListener(new bf5(this, (byte) 10));
        ow5 ow5Var = this.s;
        if (ow5Var != null && !this.y) {
            int b = ow5Var.b();
            pab pabVar2 = this.r;
            if (b != 2) {
                i2 = 4;
            }
            pabVar2.setVisibility(i2);
        }
        ldVar.addView(this.d, n0f.d(-1, -2.0f, 48, 6.0f, 0.0f, 6.0f, 0.0f));
        ldVar.addView(this.b, ct4.b());
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        return this.fragmentView;
    }

    public final void d0() {
        ArrayList arrayList = new ArrayList(nx2.r(this.currentAccount).b0);
        this.w = arrayList;
        Collections.sort(arrayList, new g23((byte) 26));
        pab pabVar = this.r;
        if (pabVar != null) {
            pabVar.e(false, true);
        }
        ow5 ow5Var = this.s;
        if (ow5Var != null) {
            ow5Var.f();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pab pabVar;
        if (i == yt7.O) {
            d0();
        } else if (i == yt7.N && (pabVar = this.r) != null) {
            pabVar.e(false, true);
        }
    }

    public final void e0(int i, View view) {
        wx5 wx5Var;
        kx2 contact;
        boolean z = false;
        if (i == 0 && !this.y) {
            try {
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                String s = nx2.r(this.currentAccount).s(0);
                intent.putExtra("android.intent.extra.TEXT", s);
                getParentActivity().startActivityForResult(Intent.createChooser(intent, s), 500);
            } catch (Exception e) {
                if4.g(e, true);
            }
        } else if ((view instanceof wx5) && (contact = (wx5Var = (wx5) view).getContact()) != null) {
            ih5 ih5Var = (ih5) this.E.get(contact.b);
            if (ih5Var != null) {
                this.f.a(ih5Var);
            } else {
                ih5 ih5Var2 = new ih5(getParentActivity(), null, contact, true, this.resourceProvider);
                qw5 qw5Var = this.f;
                ArrayList arrayList = qw5Var.c;
                rw5 rw5Var = qw5Var.f;
                rw5Var.F.add(ih5Var2);
                rw5Var.E.put(ih5Var2.getKey(), ih5Var2);
                AnimatorSet animatorSet = qw5Var.a;
                if (animatorSet != null) {
                    animatorSet.setupEndValues();
                    qw5Var.a.cancel();
                }
                qw5Var.b = false;
                AnimatorSet animatorSet2 = new AnimatorSet();
                qw5Var.a = animatorSet2;
                animatorSet2.addListener(new xw4(qw5Var, (byte) 10));
                qw5Var.a.setInterpolator(n63.h);
                qw5Var.a.setDuration(320L);
                arrayList.clear();
                arrayList.add(ObjectAnimator.ofFloat(ih5Var2, View.SCALE_X, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(ih5Var2, View.SCALE_Y, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(ih5Var2, View.ALPHA, 0.0f, 1.0f));
                qw5Var.addView(ih5Var2);
                rw5Var.e.post(new dd5(qw5Var, (byte) 22));
                ih5Var2.setOnClickListener(this);
            }
            this.b.e(!this.F.isEmpty(), true);
            if (ih5Var == null) {
                z = true;
            }
            ii2 ii2Var = wx5Var.e;
            if (ii2Var != null) {
                ii2Var.a(z, true);
            }
        }
    }

    public final void f0() {
        ArrayList arrayList = this.F;
        try {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                kx2 contact = ((ih5) arrayList.get(i2)).getContact();
                if (sb.length() != 0) {
                    sb.append(';');
                }
                sb.append((String) contact.e.get(0));
                if (i2 == 0 && arrayList.size() == 1) {
                    i = contact.l;
                }
            }
            Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + sb.toString()));
            intent.putExtra("sms_body", nx2.r(this.currentAccount).s(i));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            if4.g(e, true);
        }
        finishFragment();
    }

    @Override
    public final ce9 getListViewForSimpleGlass() {
        return this.h;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.l7));
        arrayList.add(new swb(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.m7));
        arrayList.add(new swb(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.n7));
        arrayList.add(new swb(this.h, 4, new Class[]{wx5.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, svb.Pi));
        arrayList.add(new swb(this.h, 4, new Class[]{wx5.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.i7));
        arrayList.add(new swb(this.h, 4, new Class[]{wx5.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.k7));
        arrayList.add(new swb(this.h, 262148, new Class[]{wx5.class}, new String[]{"statusTextView"}, (Drawable[]) null, (rwb) null, svb.n6));
        arrayList.add(new swb(this.f, 0, new Class[]{ih5.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Ri));
        arrayList.add(new swb(this.f, 0, new Class[]{ih5.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Si));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onClick(View view) {
        wx5 wx5Var;
        kx2 contact;
        ih5 ih5Var = (ih5) view;
        if (ih5Var.E) {
            this.G = null;
            this.f.a(ih5Var);
            this.b.e(!this.F.isEmpty(), true);
            int childCount = this.h.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.h.getChildAt(i);
                if ((childAt instanceof wx5) && (contact = (wx5Var = (wx5) childAt).getContact()) != null) {
                    boolean containsKey = this.E.containsKey(contact.b);
                    ii2 ii2Var = wx5Var.e;
                    if (ii2Var != null) {
                        ii2Var.a(containsKey, true);
                    }
                }
            }
            return;
        }
        ih5 ih5Var2 = this.G;
        if (ih5Var2 != null) {
            ih5Var2.a();
        }
        this.G = ih5Var;
        ih5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        yt7.f(this.currentAccount).b(this, yt7.O);
        yt7.f(this.currentAccount).b(this, yt7.N);
        d0();
        if (!uic.h(this.currentAccount).I) {
            nx2.r(this.currentAccount).l();
            uic.h(this.currentAccount).I = true;
            uic.h(this.currentAccount).u(false);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yt7.f(this.currentAccount).n(this, yt7.O);
        yt7.f(this.currentAccount).n(this, yt7.N);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.H = i2;
        this.I = i4;
        b0();
        pw5 pw5Var = this.d;
        if (pw5Var != null) {
            pw5Var.setTranslationY(ul.M(4.0f) + a.getCurrentActionBarHeight() + this.H);
        }
        ct4 ct4Var = this.b;
        if (ct4Var != null) {
            ct4Var.setTranslationY(-Math.max(this.I, this.J));
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            ce9 ce9Var = this.h;
            if (ce9Var != null) {
                ce9Var.E1();
            }
            if (this.f != null) {
                for (int i = 0; i < this.f.getChildCount(); i++) {
                    View childAt = this.f.getChildAt(i);
                    if (childAt instanceof ih5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void p(zad zadVar) {
        int i = zadVar.a.f(8).d;
        this.J = i;
        ct4 ct4Var = this.b;
        if (ct4Var != null) {
            ct4Var.setTranslationY(-Math.max(this.I, i));
        }
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        if (i == 3) {
            int paddingTop = this.h.getPaddingTop();
            this.d.invalidate();
            b0();
            int paddingTop2 = this.h.getPaddingTop();
            if (paddingTop2 != paddingTop) {
                this.h.scrollBy(0, paddingTop - paddingTop2);
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void J(float f, int i) {
    }
}
