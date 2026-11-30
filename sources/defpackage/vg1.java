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
public final class vg1 extends FrameLayout {
    public int E;
    public final tg1 F;
    public final ra9 G;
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
    public final q5b c;
    public TL_stories.TL_premium_boostsStatus d;
    public final trb e;
    public ScrollSlidingTextTabStrip f;
    public final ArrayList h;
    public final ArrayList n;
    public boolean r;
    public int s;
    public boolean w;
    public int x;
    public final ArrayList y;

    public vg1(q5b q5bVar, long j, trb trbVar) {
        super(q5bVar.getParentActivity());
        int i = wec.t0;
        this.b = i;
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.y = new ArrayList();
        this.E = 0;
        tg1 tg1Var = new tg1(this);
        this.F = tg1Var;
        this.K = "";
        this.L = "";
        this.M = (byte) 5;
        this.N = (byte) 5;
        this.c = q5bVar;
        Activity parentActivity = q5bVar.getParentActivity();
        this.e = trbVar;
        this.a = j;
        this.J = ef7.s1(i).M0(Long.valueOf(-j));
        ra9 ra9Var = new ra9(parentActivity, null);
        this.G = ra9Var;
        ra9Var.setSections(true);
        ra9Var.setCaptureSectionsDecoratorAllowed(true);
        ra9Var.setLayoutManager(new e76());
        lc3 lc3Var = new lc3();
        lc3Var.m = false;
        lc3Var.C = false;
        ra9Var.setItemAnimator(lc3Var);
        ra9Var.setClipToPadding(false);
        ra9Var.setOnItemClickListener(new rg1(this, parentActivity, j, trbVar, q5bVar));
        addView(ra9Var);
        ef7.s1(i).G0().a(j, new df2(this, (byte) 14));
        ra9Var.setAdapter(tg1Var);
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
        textView.setTypeface(hl.o());
        int i2 = xrb.Fj;
        vsb.X(textView, i2, null);
        textView.setTag(Integer.valueOf(i2));
        textView.setText(xd6.M0(2131748523, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i3 = xrb.Gj;
        vsb.X(textView2, i3, null);
        textView2.setTag(Integer.valueOf(i3));
        textView2.setText(xd6.M0(2131748522, null));
        textView2.setGravity(1);
        this.I.addView((View) imageView, rwe.t(120, 120, 1, 0, 0, 0, 20));
        this.I.addView(textView, rwe.t(-2, -2, 1, 0, 0, 0, 10));
        this.I.addView(textView2, rwe.r(-2, -2, 1));
        addView(this.I, rwe.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        this.I.setAlpha(0.0f);
        this.I.animate().alpha(1.0f).setDuration(200L).setStartDelay(500L).start();
        e1b.v(i, false).s();
    }

    public final void a(CountDownLatch countDownLatch, sg1 sg1Var) {
        TL_stories.TL_premium_getBoostsList tL_premium_getBoostsList = new TL_stories.TL_premium_getBoostsList();
        tL_premium_getBoostsList.limit = this.N;
        tL_premium_getBoostsList.offset = this.K;
        int i = this.b;
        tL_premium_getBoostsList.peer = ef7.s1(i).j1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tL_premium_getBoostsList, new fn0(this, countDownLatch, sg1Var, (byte) 13), 2);
    }

    public final void b(CountDownLatch countDownLatch, sg1 sg1Var) {
        TL_stories.TL_premium_getBoostsList tL_premium_getBoostsList = new TL_stories.TL_premium_getBoostsList();
        tL_premium_getBoostsList.limit = this.M;
        tL_premium_getBoostsList.gifts = true;
        tL_premium_getBoostsList.offset = this.L;
        int i = this.b;
        tL_premium_getBoostsList.peer = ef7.s1(i).j1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tL_premium_getBoostsList, new fn0(this, countDownLatch, sg1Var, (byte) 12), 2);
    }

    public final void c(Boolean bool) {
        if (this.H) {
            return;
        }
        this.H = true;
        if (bool == null) {
            Utilities.e.c(new sg1(this, (byte) 0));
        } else if (bool.booleanValue()) {
            b(null, new sg1(this, (byte) 1));
        } else {
            a(null, new sg1(this, (byte) 2));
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
            this.y.add(new ug1(1, xd6.M0(2131744544, null)));
            this.y.add(new ka(0, false));
            this.y.add(new ka(2, false));
            if (this.d.prepaid_giveaways.size() > 0) {
                this.y.add(new ug1(12, xd6.M0(2131753309, null)));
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
                this.y.add(new ug1(6, xd6.M0(2131753271, null)));
            }
            this.y.add(new ug1(13, xd6.M0(2131753591, null)));
            int i4 = 2131753589;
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
                        arrayList3.add(new ug1(boost, z3, this.E));
                    }
                    boolean z5 = this.r;
                    ArrayList arrayList4 = this.y;
                    if (z5) {
                        arrayList4.add(new ka(9, true));
                    } else {
                        arrayList4.add(new ka(7, false));
                    }
                    ArrayList arrayList5 = this.y;
                    if (gd2.V(this.J)) {
                        i4 = 2131753590;
                    }
                    arrayList5.add(new ug1(6, xd6.M0(i4, null)));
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
                    arrayList6.add(new ug1(boost2, z2, this.E));
                }
                boolean z6 = this.w;
                ArrayList arrayList7 = this.y;
                if (z6) {
                    arrayList7.add(new ka(9, true));
                } else {
                    arrayList7.add(new ka(7, false));
                }
                ArrayList arrayList8 = this.y;
                if (gd2.V(this.J)) {
                    i4 = 2131753590;
                }
                arrayList8.add(new ug1(6, xd6.M0(i4, null)));
            }
            this.y.add(new ug1(1, xd6.M0(2131748660, null)));
            this.y.add(new ug1(3, this.d.boost_url));
            if (ef7.s1(this.b).l4.X1.f && gd2.N(this.J)) {
                ArrayList arrayList9 = this.y;
                if (gd2.V(this.J)) {
                    i = 2131753254;
                } else {
                    i = 2131753253;
                }
                arrayList9.add(new ug1(6, xd6.M0(i, null)));
                this.y.add(new ka(10, true));
                ArrayList arrayList10 = this.y;
                if (gd2.V(this.J)) {
                    i2 = 2131753488;
                } else {
                    i2 = 2131753487;
                }
                arrayList10.add(new ug1(6, xd6.M0(i2, null)));
            }
        }
        tg1 tg1Var = this.F;
        if (z) {
            tg1Var.E(arrayList, this.y);
        } else {
            tg1Var.f();
        }
    }
}
