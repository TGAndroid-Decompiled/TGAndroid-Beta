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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class th1 extends FrameLayout {
    public int E;
    public final rh1 F;
    public final u99 G;
    public boolean H;
    public final LinearLayout I;
    public final TLRPC.Chat J;
    public String K;
    public String L;
    public byte M;
    public byte N;
    public int O;
    public int P;
    public final long a;
    public final int b;
    public final q4b c;
    public TL_stories.TL_premium_boostsStatus d;
    public final wqb e;
    public ScrollSlidingTextTabStrip f;
    public final ArrayList h;
    public final ArrayList n;
    public boolean r;
    public int s;
    public boolean w;
    public int x;
    public final ArrayList y;

    public th1(q4b q4bVar, long j, wqb wqbVar) {
        super(q4bVar.getParentActivity());
        int i = aec.t0;
        this.b = i;
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.y = new ArrayList();
        this.E = 0;
        rh1 rh1Var = new rh1(this);
        this.F = rh1Var;
        this.K = "";
        this.L = "";
        this.M = (byte) 5;
        this.N = (byte) 5;
        this.c = q4bVar;
        Activity parentActivity = q4bVar.getParentActivity();
        this.e = wqbVar;
        this.a = j;
        this.J = ye7.t1(i).N0(Long.valueOf(-j));
        u99 u99Var = new u99(parentActivity, null);
        this.G = u99Var;
        u99Var.setSections(true);
        u99Var.setCaptureSectionsDecoratorAllowed(true);
        u99Var.setLayoutManager(new v66());
        hd3 hd3Var = new hd3();
        hd3Var.m = false;
        hd3Var.C = false;
        u99Var.setItemAnimator(hd3Var);
        u99Var.setClipToPadding(false);
        u99Var.setOnItemClickListener(new ph1(this, parentActivity, j, wqbVar, q4bVar));
        addView(u99Var);
        ye7.t1(i).H0().a(j, new zf2(this, (byte) 14));
        u99Var.setAdapter(rh1Var);
        d(false);
        Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        this.I = linearLayout;
        linearLayout.setOrientation(1);
        ?? imageView = new ImageView(context);
        imageView.setAutoRepeat(true);
        imageView.f(2131624223, 120, 120, null);
        imageView.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hm.o());
        int i2 = brb.Fj;
        asb.X(textView, i2, null);
        textView.setTag(Integer.valueOf(i2));
        textView.setText(nd6.M0(2131748499, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i3 = brb.Gj;
        asb.X(textView2, i3, null);
        textView2.setTag(Integer.valueOf(i3));
        textView2.setText(nd6.M0(2131748498, null));
        textView2.setGravity(1);
        this.I.addView((View) imageView, dve.t(120, 120, 1, 0, 0, 0, 20));
        this.I.addView(textView, dve.t(-2, -2, 1, 0, 0, 0, 10));
        this.I.addView(textView2, dve.r(-2, -2, 1));
        addView(this.I, dve.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        this.I.setAlpha(0.0f);
        this.I.animate().alpha(1.0f).setDuration(200L).setStartDelay(500L).start();
        e0b.v(i, false).s();
    }

    public final void a(CountDownLatch countDownLatch, qh1 qh1Var) {
        TL_stories.TL_premium_getBoostsList tL_premium_getBoostsList = new TL_stories.TL_premium_getBoostsList();
        tL_premium_getBoostsList.limit = this.N;
        tL_premium_getBoostsList.offset = this.K;
        int i = this.b;
        tL_premium_getBoostsList.peer = ye7.t1(i).k1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tL_premium_getBoostsList, new fo0(this, countDownLatch, qh1Var, (byte) 13), 2);
    }

    public final void b(CountDownLatch countDownLatch, qh1 qh1Var) {
        TL_stories.TL_premium_getBoostsList tL_premium_getBoostsList = new TL_stories.TL_premium_getBoostsList();
        tL_premium_getBoostsList.limit = this.M;
        tL_premium_getBoostsList.gifts = true;
        tL_premium_getBoostsList.offset = this.L;
        int i = this.b;
        tL_premium_getBoostsList.peer = ye7.t1(i).k1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tL_premium_getBoostsList, new fo0(this, countDownLatch, qh1Var, (byte) 12), 2);
    }

    public final void c(Boolean bool) {
        if (this.H) {
            return;
        }
        this.H = true;
        if (bool == null) {
            Utilities.e.c(new qh1(this, (byte) 0));
        } else if (bool.booleanValue()) {
            b(null, new qh1(this, (byte) 1));
        } else {
            a(null, new qh1(this, (byte) 2));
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
            this.y.add(new ka(4, false));
            this.y.add(new sh1(1, nd6.M0(2131744520, null)));
            this.y.add(new ka(0, false));
            this.y.add(new ka(2, false));
            if (this.d.prepaid_giveaways.size() > 0) {
                this.y.add(new sh1(12, nd6.M0(2131753285, null)));
                for (int i3 = 0; i3 < this.d.prepaid_giveaways.size(); i3++) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = this.d.prepaid_giveaways.get(i3);
                    ArrayList arrayList2 = this.y;
                    if (i3 == this.d.prepaid_giveaways.size() - 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    ?? kaVar = new ka(11, true);
                    kaVar.e = prepaidGiveaway;
                    kaVar.f = z4;
                    arrayList2.add(kaVar);
                }
                this.y.add(new sh1(6, nd6.M0(2131753247, null)));
            }
            this.y.add(new sh1(13, nd6.M0(2131753567, null)));
            int i4 = 2131753565;
            if (this.E == 0) {
                if (this.h.isEmpty()) {
                    this.y.add(new ka(8, false));
                    this.y.add(new ka(2, false));
                } else {
                    for (int i5 = 0; i5 < this.h.size(); i5++) {
                        ArrayList arrayList3 = this.y;
                        TL_stories.Boost boost = (TL_stories.Boost) this.h.get(i5);
                        if (i5 == this.h.size() - 1 && !this.r) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        arrayList3.add(new sh1(boost, z3, this.E));
                    }
                    boolean z5 = this.r;
                    ArrayList arrayList4 = this.y;
                    if (z5) {
                        arrayList4.add(new ka(9, true));
                    } else {
                        arrayList4.add(new ka(7, false));
                    }
                    ArrayList arrayList5 = this.y;
                    if (de2.V(this.J)) {
                        i4 = 2131753566;
                    }
                    arrayList5.add(new sh1(6, nd6.M0(i4, null)));
                }
            } else if (this.n.isEmpty()) {
                this.y.add(new ka(8, false));
                this.y.add(new ka(2, false));
            } else {
                for (int i6 = 0; i6 < this.n.size(); i6++) {
                    ArrayList arrayList6 = this.y;
                    TL_stories.Boost boost2 = (TL_stories.Boost) this.n.get(i6);
                    if (i6 == this.n.size() - 1 && !this.w) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    arrayList6.add(new sh1(boost2, z2, this.E));
                }
                boolean z6 = this.w;
                ArrayList arrayList7 = this.y;
                if (z6) {
                    arrayList7.add(new ka(9, true));
                } else {
                    arrayList7.add(new ka(7, false));
                }
                ArrayList arrayList8 = this.y;
                if (de2.V(this.J)) {
                    i4 = 2131753566;
                }
                arrayList8.add(new sh1(6, nd6.M0(i4, null)));
            }
            this.y.add(new sh1(1, nd6.M0(2131748636, null)));
            this.y.add(new sh1(3, this.d.boost_url));
            if (ye7.t1(this.b).m4.W1.f && de2.N(this.J)) {
                ArrayList arrayList9 = this.y;
                if (de2.V(this.J)) {
                    i = 2131753230;
                } else {
                    i = 2131753229;
                }
                arrayList9.add(new sh1(6, nd6.M0(i, null)));
                this.y.add(new ka(10, true));
                ArrayList arrayList10 = this.y;
                if (de2.V(this.J)) {
                    i2 = 2131753464;
                } else {
                    i2 = 2131753463;
                }
                arrayList10.add(new sh1(6, nd6.M0(i2, null)));
            }
        }
        rh1 rh1Var = this.F;
        if (z) {
            rh1Var.E(arrayList, this.y);
        } else {
            rh1Var.f();
        }
    }
}
