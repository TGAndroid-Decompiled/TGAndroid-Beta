package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class rj1 extends FrameLayout {
    public int H;
    public final pj1 I;
    public final oo9 J;
    public boolean K;
    public final LinearLayout L;
    public final TLRPC.Chat M;
    public String N;
    public String O;
    public byte P;
    public byte Q;
    public int R;
    public int S;
    public final long a;
    public final int b;
    public final elb c;
    public opc d;
    public final krd e;
    public ScrollSlidingTextTabStrip f;
    public final ArrayList h;
    public final ArrayList n;
    public boolean r;
    public int s;
    public boolean w;
    public int x;
    public final ArrayList y;

    public rj1(elb elbVar, long j, krd krdVar) {
        super(elbVar.getParentActivity());
        int i = mfe.w0;
        this.b = i;
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.y = new ArrayList();
        this.H = 0;
        pj1 pj1Var = new pj1(this);
        this.I = pj1Var;
        this.N = "";
        this.O = "";
        this.P = (byte) 5;
        this.Q = (byte) 5;
        this.c = elbVar;
        Activity parentActivity = elbVar.getParentActivity();
        this.e = krdVar;
        this.a = j;
        this.M = kq7.w1(i).O0(Long.valueOf(-j));
        oo9 oo9Var = new oo9(parentActivity, null);
        this.J = oo9Var;
        oo9Var.setSections(true);
        oo9Var.setCaptureSectionsDecoratorAllowed(true);
        oo9Var.setLayoutManager(new xh6());
        lh3 lh3Var = new lh3();
        lh3Var.m = false;
        lh3Var.C = false;
        oo9Var.setItemAnimator(lh3Var);
        oo9Var.setClipToPadding(false);
        oo9Var.setOnItemClickListener(new nj1(this, parentActivity, j, krdVar, elbVar));
        addView(oo9Var);
        kq7.w1(i).I0().a(j, new yi2(this, (byte) 13));
        oo9Var.setAdapter(pj1Var);
        d(false);
        Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        this.L = linearLayout;
        linearLayout.setOrientation(1);
        ?? imageView = new ImageView(context);
        imageView.setAutoRepeat(true);
        imageView.f(2131624240, 120, 120, null);
        imageView.d();
        TextView k = de9.k(context, 1, 20.0f);
        k.setTypeface(an.o());
        int i2 = ord.xj;
        qsd.X(k, i2, null);
        k.setTag(Integer.valueOf(i2));
        k.setText(qo6.M0(2131748416, null));
        k.setGravity(1);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 15.0f);
        int i3 = ord.yj;
        qsd.X(textView, i3, null);
        textView.setTag(Integer.valueOf(i3));
        textView.setText(qo6.M0(2131748415, null));
        textView.setGravity(1);
        this.L.addView((View) imageView, tzg.t(120, 120, 1, 0, 0, 0, 20));
        this.L.addView(k, tzg.t(-2, -2, 1, 0, 0, 0, 10));
        this.L.addView(textView, tzg.r(-2, -2, 1));
        addView(this.L, tzg.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        this.L.setAlpha(0.0f);
        this.L.animate().alpha(1.0f).setDuration(200L).setStartDelay(500L).start();
        sgb.v(i, false).s();
    }

    public final void a(CountDownLatch countDownLatch, oj1 oj1Var) {
        ?? tLMethod = new TLMethod();
        tLMethod.limit = this.Q;
        tLMethod.offset = this.N;
        int i = this.b;
        tLMethod.peer = kq7.w1(i).n1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new aq0(this, countDownLatch, oj1Var, (byte) 13), 2);
    }

    public final void b(CountDownLatch countDownLatch, oj1 oj1Var) {
        ?? tLMethod = new TLMethod();
        tLMethod.limit = this.P;
        tLMethod.gifts = true;
        tLMethod.offset = this.O;
        int i = this.b;
        tLMethod.peer = kq7.w1(i).n1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new aq0(this, countDownLatch, oj1Var, (byte) 12), 2);
    }

    public final void c(Boolean bool) {
        if (this.K) {
            return;
        }
        this.K = true;
        if (bool == null) {
            Utilities.e.b(new oj1(this, (byte) 0));
        } else if (bool.booleanValue()) {
            b(null, new oj1(this, (byte) 1));
        } else {
            a(null, new oj1(this, (byte) 2));
        }
    }

    public final void d(boolean z) {
        boolean z2;
        int i;
        int i2;
        boolean z3;
        boolean z4;
        ArrayList arrayList = new ArrayList(this.y);
        this.y.clear();
        if (this.d != null) {
            this.y.add(new na(4, false));
            this.y.add(new qj1(1, qo6.M0(2131744348, null)));
            this.y.add(new na(0, false));
            this.y.add(new na(2, false));
            if (this.d.prepaid_giveaways.size() > 0) {
                this.y.add(new qj1(12, qo6.M0(2131753279, null)));
                for (int i3 = 0; i3 < this.d.prepaid_giveaways.size(); i3++) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = this.d.prepaid_giveaways.get(i3);
                    ArrayList arrayList2 = this.y;
                    if (i3 == this.d.prepaid_giveaways.size() - 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    ?? naVar = new na(11, true);
                    naVar.e = prepaidGiveaway;
                    naVar.f = z4;
                    arrayList2.add(naVar);
                }
                this.y.add(new qj1(6, qo6.M0(2131753241, null)));
            }
            this.y.add(new qj1(13, qo6.M0(2131753561, null)));
            int i4 = 2131753559;
            if (this.H == 0) {
                if (this.h.isEmpty()) {
                    this.y.add(new na(8, false));
                    this.y.add(new na(2, false));
                } else {
                    for (int i5 = 0; i5 < this.h.size(); i5++) {
                        ArrayList arrayList3 = this.y;
                        TL_stories.Boost boost = (TL_stories.Boost) this.h.get(i5);
                        if (i5 == this.h.size() - 1 && !this.r) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        arrayList3.add(new qj1(boost, z3, this.H));
                    }
                    boolean z5 = this.r;
                    ArrayList arrayList4 = this.y;
                    if (z5) {
                        arrayList4.add(new na(9, true));
                    } else {
                        arrayList4.add(new na(7, false));
                    }
                    ArrayList arrayList5 = this.y;
                    if (yg2.V(this.M)) {
                        i4 = 2131753560;
                    }
                    arrayList5.add(new qj1(6, qo6.M0(i4, null)));
                }
            } else if (this.n.isEmpty()) {
                this.y.add(new na(8, false));
                this.y.add(new na(2, false));
            } else {
                for (int i6 = 0; i6 < this.n.size(); i6++) {
                    ArrayList arrayList6 = this.y;
                    TL_stories.Boost boost2 = (TL_stories.Boost) this.n.get(i6);
                    if (i6 == this.n.size() - 1 && !this.w) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    arrayList6.add(new qj1(boost2, z2, this.H));
                }
                boolean z6 = this.w;
                ArrayList arrayList7 = this.y;
                if (z6) {
                    arrayList7.add(new na(9, true));
                } else {
                    arrayList7.add(new na(7, false));
                }
                ArrayList arrayList8 = this.y;
                if (yg2.V(this.M)) {
                    i4 = 2131753560;
                }
                arrayList8.add(new qj1(6, qo6.M0(i4, null)));
            }
            this.y.add(new qj1(1, qo6.M0(2131748553, null)));
            this.y.add(new qj1(3, this.d.boost_url));
            if (kq7.w1(this.b).r4.f2.f && yg2.N(this.M)) {
                ArrayList arrayList9 = this.y;
                if (yg2.V(this.M)) {
                    i = 2131753224;
                } else {
                    i = 2131753223;
                }
                arrayList9.add(new qj1(6, qo6.M0(i, null)));
                this.y.add(new na(10, true));
                ArrayList arrayList10 = this.y;
                if (yg2.V(this.M)) {
                    i2 = 2131753458;
                } else {
                    i2 = 2131753457;
                }
                arrayList10.add(new qj1(6, qo6.M0(i2, null)));
            }
        }
        pj1 pj1Var = this.I;
        if (z) {
            pj1Var.E(arrayList, this.y);
        } else {
            pj1Var.f();
        }
    }
}
