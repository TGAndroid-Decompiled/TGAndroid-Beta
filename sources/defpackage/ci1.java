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
public final class ci1 extends FrameLayout {
    public int E;
    public final ai1 F;
    public final ye9 G;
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
    public final cab c;
    public TL_stories.TL_premium_boostsStatus d;
    public final ewb e;
    public ScrollSlidingTextTabStrip f;
    public final ArrayList h;
    public final ArrayList n;
    public boolean r;
    public int s;
    public boolean w;
    public int x;
    public final ArrayList y;

    public ci1(cab cabVar, long j, ewb ewbVar) {
        super(cabVar.getParentActivity());
        int i = djc.t0;
        this.b = i;
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.y = new ArrayList();
        this.E = 0;
        ai1 ai1Var = new ai1(this);
        this.F = ai1Var;
        this.K = "";
        this.L = "";
        this.M = (byte) 5;
        this.N = (byte) 5;
        this.c = cabVar;
        Activity parentActivity = cabVar.getParentActivity();
        this.e = ewbVar;
        this.a = j;
        this.J = li7.s1(i).M0(Long.valueOf(-j));
        ye9 ye9Var = new ye9(parentActivity, null);
        this.G = ye9Var;
        ye9Var.setSections(true);
        ye9Var.setCaptureSectionsDecoratorAllowed(true);
        ye9Var.setLayoutManager(new pa6());
        he3 he3Var = new he3();
        he3Var.m = false;
        he3Var.C = false;
        ye9Var.setItemAnimator(he3Var);
        ye9Var.setClipToPadding(false);
        ye9Var.setOnItemClickListener(new yh1(this, parentActivity, j, ewbVar, cabVar));
        addView(ye9Var);
        li7.s1(i).G0().a(j, new rg2(this, (byte) 14));
        ye9Var.setAdapter(ai1Var);
        d(false);
        Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        this.I = linearLayout;
        linearLayout.setOrientation(1);
        ?? imageView = new ImageView(context);
        imageView.setAutoRepeat(true);
        imageView.f(2131624226, 120, 120, null);
        imageView.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(am.o());
        int i2 = jwb.Dj;
        hxb.X(textView, i2, null);
        textView.setTag(Integer.valueOf(i2));
        textView.setText(jh6.M0(2131748504, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i3 = jwb.Ej;
        hxb.X(textView2, i3, null);
        textView2.setTag(Integer.valueOf(i3));
        textView2.setText(jh6.M0(2131748503, null));
        textView2.setGravity(1);
        this.I.addView((View) imageView, b1f.t(120, 120, 1, 0, 0, 0, 20));
        this.I.addView(textView, b1f.t(-2, -2, 1, 0, 0, 0, 10));
        this.I.addView(textView2, b1f.r(-2, -2, 1));
        addView(this.I, b1f.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        this.I.setAlpha(0.0f);
        this.I.animate().alpha(1.0f).setDuration(200L).setStartDelay(500L).start();
        o5b.v(i, false).s();
    }

    public final void a(CountDownLatch countDownLatch, zh1 zh1Var) {
        TL_stories.TL_premium_getBoostsList tL_premium_getBoostsList = new TL_stories.TL_premium_getBoostsList();
        tL_premium_getBoostsList.limit = this.N;
        tL_premium_getBoostsList.offset = this.K;
        int i = this.b;
        tL_premium_getBoostsList.peer = li7.s1(i).j1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tL_premium_getBoostsList, new oo0(this, countDownLatch, zh1Var, (byte) 13), 2);
    }

    public final void b(CountDownLatch countDownLatch, zh1 zh1Var) {
        TL_stories.TL_premium_getBoostsList tL_premium_getBoostsList = new TL_stories.TL_premium_getBoostsList();
        tL_premium_getBoostsList.limit = this.M;
        tL_premium_getBoostsList.gifts = true;
        tL_premium_getBoostsList.offset = this.L;
        int i = this.b;
        tL_premium_getBoostsList.peer = li7.s1(i).j1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tL_premium_getBoostsList, new oo0(this, countDownLatch, zh1Var, (byte) 12), 2);
    }

    public final void c(Boolean bool) {
        if (this.H) {
            return;
        }
        this.H = true;
        if (bool == null) {
            Utilities.e.b(new zh1(this, (byte) 0));
        } else if (bool.booleanValue()) {
            b(null, new zh1(this, (byte) 1));
        } else {
            a(null, new zh1(this, (byte) 2));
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
            this.y.add(new ma(4, false));
            this.y.add(new bi1(1, jh6.M0(2131744471, null)));
            this.y.add(new ma(0, false));
            this.y.add(new ma(2, false));
            if (this.d.prepaid_giveaways.size() > 0) {
                this.y.add(new bi1(12, jh6.M0(2131753311, null)));
                for (int i3 = 0; i3 < this.d.prepaid_giveaways.size(); i3++) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = this.d.prepaid_giveaways.get(i3);
                    ArrayList arrayList2 = this.y;
                    if (i3 == this.d.prepaid_giveaways.size() - 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    ?? maVar = new ma(11, true);
                    maVar.e = prepaidGiveaway;
                    maVar.f = z4;
                    arrayList2.add(maVar);
                }
                this.y.add(new bi1(6, jh6.M0(2131753273, null)));
            }
            this.y.add(new bi1(13, jh6.M0(2131753593, null)));
            int i4 = 2131753591;
            if (this.E == 0) {
                if (this.h.isEmpty()) {
                    this.y.add(new ma(8, false));
                    this.y.add(new ma(2, false));
                } else {
                    for (int i5 = 0; i5 < this.h.size(); i5++) {
                        ArrayList arrayList3 = this.y;
                        TL_stories.Boost boost = (TL_stories.Boost) this.h.get(i5);
                        if (i5 == this.h.size() - 1 && !this.r) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        arrayList3.add(new bi1(boost, z3, this.E));
                    }
                    boolean z5 = this.r;
                    ArrayList arrayList4 = this.y;
                    if (z5) {
                        arrayList4.add(new ma(9, true));
                    } else {
                        arrayList4.add(new ma(7, false));
                    }
                    ArrayList arrayList5 = this.y;
                    if (ve2.V(this.J)) {
                        i4 = 2131753592;
                    }
                    arrayList5.add(new bi1(6, jh6.M0(i4, null)));
                }
            } else if (this.n.isEmpty()) {
                this.y.add(new ma(8, false));
                this.y.add(new ma(2, false));
            } else {
                for (int i6 = 0; i6 < this.n.size(); i6++) {
                    ArrayList arrayList6 = this.y;
                    TL_stories.Boost boost2 = (TL_stories.Boost) this.n.get(i6);
                    if (i6 == this.n.size() - 1 && !this.w) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    arrayList6.add(new bi1(boost2, z2, this.E));
                }
                boolean z6 = this.w;
                ArrayList arrayList7 = this.y;
                if (z6) {
                    arrayList7.add(new ma(9, true));
                } else {
                    arrayList7.add(new ma(7, false));
                }
                ArrayList arrayList8 = this.y;
                if (ve2.V(this.J)) {
                    i4 = 2131753592;
                }
                arrayList8.add(new bi1(6, jh6.M0(i4, null)));
            }
            this.y.add(new bi1(1, jh6.M0(2131748641, null)));
            this.y.add(new bi1(3, this.d.boost_url));
            if (li7.s1(this.b).n4.Y1.f && ve2.N(this.J)) {
                ArrayList arrayList9 = this.y;
                if (ve2.V(this.J)) {
                    i = 2131753256;
                } else {
                    i = 2131753255;
                }
                arrayList9.add(new bi1(6, jh6.M0(i, null)));
                this.y.add(new ma(10, true));
                ArrayList arrayList10 = this.y;
                if (ve2.V(this.J)) {
                    i2 = 2131753490;
                } else {
                    i2 = 2131753489;
                }
                arrayList10.add(new bi1(6, jh6.M0(i2, null)));
            }
        }
        ai1 ai1Var = this.F;
        if (z) {
            ai1Var.E(arrayList, this.y);
        } else {
            ai1Var.f();
        }
    }
}
