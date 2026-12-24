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
import org.telegram.tlgen.TLMethod_premium_getBoostsList;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class ci1 extends FrameLayout {
    public int E;
    public final ai1 F;
    public final bi9 G;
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
    public final pdb c;
    public TL_stories.TL_premium_boostsStatus d;
    public final k0c e;
    public ScrollSlidingTextTabStrip f;
    public final ArrayList h;
    public final ArrayList n;
    public boolean r;
    public int s;
    public boolean w;
    public int x;
    public final ArrayList y;

    public ci1(pdb pdbVar, long j, k0c k0cVar) {
        super(pdbVar.getParentActivity());
        int i = znc.t0;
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
        this.c = pdbVar;
        Activity parentActivity = pdbVar.getParentActivity();
        this.e = k0cVar;
        this.a = j;
        this.J = pk7.u1(i).M0(Long.valueOf(-j));
        bi9 bi9Var = new bi9(parentActivity, null);
        this.G = bi9Var;
        bi9Var.setSections(true);
        bi9Var.setCaptureSectionsDecoratorAllowed(true);
        bi9Var.setLayoutManager(new cc6());
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        bi9Var.setItemAnimator(qe3Var);
        bi9Var.setClipToPadding(false);
        bi9Var.setOnItemClickListener(new yh1(this, parentActivity, j, k0cVar, pdbVar));
        addView(bi9Var);
        pk7.u1(i).G0().a(j, new ah2(this, (byte) 14));
        bi9Var.setAdapter(ai1Var);
        d(false);
        Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        this.I = linearLayout;
        linearLayout.setOrientation(1);
        ?? imageView = new ImageView(context);
        imageView.setAutoRepeat(true);
        imageView.f(2131624227, 120, 120, null);
        imageView.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        int i2 = p0c.xj;
        r1c.X(textView, i2, null);
        textView.setTag(Integer.valueOf(i2));
        textView.setText(wi6.M0(2131748446, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i3 = p0c.yj;
        r1c.X(textView2, i3, null);
        textView2.setTag(Integer.valueOf(i3));
        textView2.setText(wi6.M0(2131748445, null));
        textView2.setGravity(1);
        this.I.addView((View) imageView, n6f.t(120, 120, 1, 0, 0, 0, 20));
        this.I.addView(textView, n6f.t(-2, -2, 1, 0, 0, 0, 10));
        this.I.addView(textView2, n6f.r(-2, -2, 1));
        addView(this.I, n6f.d(240, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        this.I.setAlpha(0.0f);
        this.I.animate().alpha(1.0f).setDuration(200L).setStartDelay(500L).start();
        a9b.v(i, false).s();
    }

    public final void a(CountDownLatch countDownLatch, zh1 zh1Var) {
        TLMethod_premium_getBoostsList tLMethod_premium_getBoostsList = new TLMethod_premium_getBoostsList();
        tLMethod_premium_getBoostsList.limit = this.N;
        tLMethod_premium_getBoostsList.offset = this.K;
        int i = this.b;
        tLMethod_premium_getBoostsList.peer = pk7.u1(i).l1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_premium_getBoostsList, new mo0(this, countDownLatch, zh1Var, (byte) 13), 2);
    }

    public final void b(CountDownLatch countDownLatch, zh1 zh1Var) {
        TLMethod_premium_getBoostsList tLMethod_premium_getBoostsList = new TLMethod_premium_getBoostsList();
        tLMethod_premium_getBoostsList.limit = this.M;
        tLMethod_premium_getBoostsList.gifts = true;
        tLMethod_premium_getBoostsList.offset = this.L;
        int i = this.b;
        tLMethod_premium_getBoostsList.peer = pk7.u1(i).l1(this.a);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_premium_getBoostsList, new mo0(this, countDownLatch, zh1Var, (byte) 12), 2);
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
            this.y.add(new na(4, false));
            this.y.add(new bi1(1, wi6.M0(2131744376, null)));
            this.y.add(new na(0, false));
            this.y.add(new na(2, false));
            if (this.d.prepaid_giveaways.size() > 0) {
                this.y.add(new bi1(12, wi6.M0(2131753311, null)));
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
                this.y.add(new bi1(6, wi6.M0(2131753273, null)));
            }
            this.y.add(new bi1(13, wi6.M0(2131753593, null)));
            int i4 = 2131753591;
            if (this.E == 0) {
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
                        arrayList3.add(new bi1(boost, z3, this.E));
                    }
                    boolean z5 = this.r;
                    ArrayList arrayList4 = this.y;
                    if (z5) {
                        arrayList4.add(new na(9, true));
                    } else {
                        arrayList4.add(new na(7, false));
                    }
                    ArrayList arrayList5 = this.y;
                    if (bf2.V(this.J)) {
                        i4 = 2131753592;
                    }
                    arrayList5.add(new bi1(6, wi6.M0(i4, null)));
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
                    arrayList6.add(new bi1(boost2, z2, this.E));
                }
                boolean z6 = this.w;
                ArrayList arrayList7 = this.y;
                if (z6) {
                    arrayList7.add(new na(9, true));
                } else {
                    arrayList7.add(new na(7, false));
                }
                ArrayList arrayList8 = this.y;
                if (bf2.V(this.J)) {
                    i4 = 2131753592;
                }
                arrayList8.add(new bi1(6, wi6.M0(i4, null)));
            }
            this.y.add(new bi1(1, wi6.M0(2131748583, null)));
            this.y.add(new bi1(3, this.d.boost_url));
            if (pk7.u1(this.b).n4.d2.f && bf2.N(this.J)) {
                ArrayList arrayList9 = this.y;
                if (bf2.V(this.J)) {
                    i = 2131753256;
                } else {
                    i = 2131753255;
                }
                arrayList9.add(new bi1(6, wi6.M0(i, null)));
                this.y.add(new na(10, true));
                ArrayList arrayList10 = this.y;
                if (bf2.V(this.J)) {
                    i2 = 2131753490;
                } else {
                    i2 = 2131753489;
                }
                arrayList10.add(new bi1(6, wi6.M0(i2, null)));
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
