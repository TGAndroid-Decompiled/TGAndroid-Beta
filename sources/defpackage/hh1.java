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
public final class hh1 extends FrameLayout {
    public int E;
    public final fh1 F;
    public final ub9 G;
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
    public final w6b c;
    public TL_stories.TL_premium_boostsStatus d;
    public final atb e;
    public ScrollSlidingTextTabStrip f;
    public final ArrayList h;
    public final ArrayList n;
    public boolean r;
    public int s;
    public boolean w;
    public int x;
    public final ArrayList y;

    public hh1(w6b w6bVar, long j, atb atbVar) {
        super(w6bVar.getParentActivity());
        int i = dgc.t0;
        this.b = i;
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.y = new ArrayList();
        this.E = 0;
        fh1 fh1Var = new fh1(this);
        this.F = fh1Var;
        this.K = "";
        this.L = "";
        this.M = (byte) 5;
        this.N = (byte) 5;
        this.c = w6bVar;
        Activity parentActivity = w6bVar.getParentActivity();
        this.e = atbVar;
        this.a = j;
        this.J = fg7.s1(i).M0(Long.valueOf(-j));
        ub9 ub9Var = new ub9(parentActivity, null);
        this.G = ub9Var;
        ub9Var.setSections(true);
        ub9Var.setCaptureSectionsDecoratorAllowed(true);
        ub9Var.setLayoutManager(new a86());
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        ub9Var.setItemAnimator(fd3Var);
        ub9Var.setClipToPadding(false);
        ub9Var.setOnItemClickListener(new dh1(this, parentActivity, j, atbVar, w6bVar));
        addView(ub9Var);
        fg7.s1(i).G0().a(j, new wf2(this, (byte) 14));
        ub9Var.setAdapter(fh1Var);
        d(false);
        Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        this.I = linearLayout;
        linearLayout.setOrientation(1);
        ?? imageView = new ImageView(context);
        imageView.setAutoRepeat(true);
        imageView.f(2131624225, 120, 120, null);
        imageView.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        int i2 = etb.Fj;
        cub.X(textView, i2, null);
        textView.setTag(Integer.valueOf(i2));
        textView.setText(ue6.M0(2131748520, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i3 = etb.Gj;
        cub.X(textView2, i3, null);
        textView2.setTag(Integer.valueOf(i3));
        textView2.setText(ue6.M0(2131748519, null));
        textView2.setGravity(1);
        this.I.addView((View) imageView, vxe.t(120, 120, 1, 0, 0, 0, 20));
        this.I.addView(textView, vxe.t(-2, -2, 1, 0, 0, 0, 10));
        this.I.addView(textView2, vxe.r(-2, -2, 1));
        addView(this.I, vxe.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        this.I.setAlpha(0.0f);
        this.I.animate().alpha(1.0f).setDuration(200L).setStartDelay(500L).start();
        j2b.v(i, false).s();
    }

    public final void a(CountDownLatch countDownLatch, eh1 eh1Var) {
        TL_stories.TL_premium_getBoostsList tL_premium_getBoostsList = new TL_stories.TL_premium_getBoostsList();
        tL_premium_getBoostsList.limit = this.N;
        tL_premium_getBoostsList.offset = this.K;
        int i = this.b;
        tL_premium_getBoostsList.peer = fg7.s1(i).j1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tL_premium_getBoostsList, new qn0(this, countDownLatch, eh1Var, (byte) 13), 2);
    }

    public final void b(CountDownLatch countDownLatch, eh1 eh1Var) {
        TL_stories.TL_premium_getBoostsList tL_premium_getBoostsList = new TL_stories.TL_premium_getBoostsList();
        tL_premium_getBoostsList.limit = this.M;
        tL_premium_getBoostsList.gifts = true;
        tL_premium_getBoostsList.offset = this.L;
        int i = this.b;
        tL_premium_getBoostsList.peer = fg7.s1(i).j1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tL_premium_getBoostsList, new qn0(this, countDownLatch, eh1Var, (byte) 12), 2);
    }

    public final void c(Boolean bool) {
        if (this.H) {
            return;
        }
        this.H = true;
        if (bool == null) {
            Utilities.e.c(new eh1(this, (byte) 0));
        } else if (bool.booleanValue()) {
            b(null, new eh1(this, (byte) 1));
        } else {
            a(null, new eh1(this, (byte) 2));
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
            this.y.add(new ja(4, false));
            this.y.add(new gh1(1, ue6.M0(2131744539, null)));
            this.y.add(new ja(0, false));
            this.y.add(new ja(2, false));
            if (this.d.prepaid_giveaways.size() > 0) {
                this.y.add(new gh1(12, ue6.M0(2131753309, null)));
                for (int i3 = 0; i3 < this.d.prepaid_giveaways.size(); i3++) {
                    TL_stories.PrepaidGiveaway prepaidGiveaway = this.d.prepaid_giveaways.get(i3);
                    ArrayList arrayList2 = this.y;
                    if (i3 == this.d.prepaid_giveaways.size() - 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    ?? jaVar = new ja(11, true);
                    jaVar.e = prepaidGiveaway;
                    jaVar.f = z4;
                    arrayList2.add(jaVar);
                }
                this.y.add(new gh1(6, ue6.M0(2131753271, null)));
            }
            this.y.add(new gh1(13, ue6.M0(2131753591, null)));
            int i4 = 2131753589;
            if (this.E == 0) {
                if (this.h.isEmpty()) {
                    this.y.add(new ja(8, false));
                    this.y.add(new ja(2, false));
                } else {
                    for (int i5 = 0; i5 < this.h.size(); i5++) {
                        ArrayList arrayList3 = this.y;
                        TL_stories.Boost boost = (TL_stories.Boost) this.h.get(i5);
                        if (i5 == this.h.size() - 1 && !this.r) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        arrayList3.add(new gh1(boost, z3, this.E));
                    }
                    boolean z5 = this.r;
                    ArrayList arrayList4 = this.y;
                    if (z5) {
                        arrayList4.add(new ja(9, true));
                    } else {
                        arrayList4.add(new ja(7, false));
                    }
                    ArrayList arrayList5 = this.y;
                    if (ae2.V(this.J)) {
                        i4 = 2131753590;
                    }
                    arrayList5.add(new gh1(6, ue6.M0(i4, null)));
                }
            } else if (this.n.isEmpty()) {
                this.y.add(new ja(8, false));
                this.y.add(new ja(2, false));
            } else {
                for (int i6 = 0; i6 < this.n.size(); i6++) {
                    ArrayList arrayList6 = this.y;
                    TL_stories.Boost boost2 = (TL_stories.Boost) this.n.get(i6);
                    if (i6 == this.n.size() - 1 && !this.w) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    arrayList6.add(new gh1(boost2, z2, this.E));
                }
                boolean z6 = this.w;
                ArrayList arrayList7 = this.y;
                if (z6) {
                    arrayList7.add(new ja(9, true));
                } else {
                    arrayList7.add(new ja(7, false));
                }
                ArrayList arrayList8 = this.y;
                if (ae2.V(this.J)) {
                    i4 = 2131753590;
                }
                arrayList8.add(new gh1(6, ue6.M0(i4, null)));
            }
            this.y.add(new gh1(1, ue6.M0(2131748657, null)));
            this.y.add(new gh1(3, this.d.boost_url));
            if (fg7.s1(this.b).l4.X1.f && ae2.N(this.J)) {
                ArrayList arrayList9 = this.y;
                if (ae2.V(this.J)) {
                    i = 2131753254;
                } else {
                    i = 2131753253;
                }
                arrayList9.add(new gh1(6, ue6.M0(i, null)));
                this.y.add(new ja(10, true));
                ArrayList arrayList10 = this.y;
                if (ae2.V(this.J)) {
                    i2 = 2131753488;
                } else {
                    i2 = 2131753487;
                }
                arrayList10.add(new gh1(6, ue6.M0(i2, null)));
            }
        }
        fh1 fh1Var = this.F;
        if (z) {
            fh1Var.E(arrayList, this.y);
        } else {
            fh1Var.f();
        }
    }
}
