package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class c7b {
    public final x6b a;
    public final bb7 b;
    public final gw1 c;
    public final e41 d;
    public final y31 e;
    public final d7b f;
    public final boolean g;
    public long h;
    public long k;
    public boolean l;
    public boolean m;
    public h5b o;
    public final a7b p;
    public final e7b q;
    public boolean i = false;
    public boolean j = false;
    public Long n = null;

    public c7b(e7b e7bVar, x6b x6bVar, bb7 bb7Var, gw1 gw1Var, boolean z) {
        this.q = e7bVar;
        boolean z2 = false;
        a7b a7bVar = new a7b(this, (byte) 0);
        this.p = a7bVar;
        this.a = x6bVar;
        this.b = bb7Var;
        this.c = gw1Var;
        Context q = e7b.q(gw1Var);
        y31 y31Var = new y31(q, gw1Var.Ga);
        this.e = y31Var;
        y31Var.a.f(2131624224, 32, 32, null);
        y31Var.b.setText(d());
        c41 c41Var = new c41(gw1Var.Ga, q, true, false);
        c41Var.e(ii6.M0(2131744583, null));
        c41Var.b = new a7b(this, (byte) 1);
        ?? x31Var = new x31(q, gw1Var.Ga);
        this.f = x31Var;
        x31Var.b = 5000L;
        int i = eyb.pj;
        ew1 ew1Var = gw1Var.Ga;
        kja kjaVar = new kja((byte) 15);
        kja kjaVar2 = new kja((byte) 16);
        int P = gzb.P(i, -1, 0, 0.0f, ew1Var);
        kjaVar2.e(P, x31Var);
        azb w = gzb.w(101, x31Var);
        w.c(i, -1, 0, 0.0f, ew1Var);
        w.n = kjaVar;
        w.o = kjaVar2;
        w.m = false;
        w.g = P;
        c41Var.addView((View) x31Var, j3f.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        c41Var.e.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(30.0f), bm.M(8.0f));
        y31Var.setButton(c41Var);
        e41 b = m41.b0(gw1Var).b(y31Var, -1);
        this.d = b;
        b.s = false;
        if (z) {
            b.k(true);
            this.m = true;
        }
        b.w = a7bVar;
        this.h = 0L;
        System.currentTimeMillis();
        if (bb7Var.k.reactions != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= bb7Var.k.reactions.results.size()) {
                    break;
                } else if (bb7Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid) {
                    z2 = bb7Var.k.reactions.results.get(i2).chosen;
                    break;
                } else {
                    i2++;
                }
            }
        }
        this.g = z2;
    }

    public final void a() {
        e7b e7bVar = this.q;
        int i = e7bVar.a;
        bm.r(this.p);
        this.j = true;
        this.d.b();
        h5b h5bVar = this.o;
        if (h5bVar != null) {
            h5bVar.c();
        }
        boolean z = this.g;
        long c = c();
        bb7 bb7Var = this.b;
        bb7Var.f((int) (-this.h), c, z);
        e7bVar.g -= this.h;
        sv7.f(i).k(sv7.B3, new Object[0]);
        sv7.f(i).k(sv7.q1, Long.valueOf(bb7.B0(bb7Var.k)), Integer.valueOf(bb7Var.f1()), bb7Var.k.reactions);
        if (e7bVar.B == this) {
            e7bVar.B = null;
        }
    }

    public final void b() {
        bb7 bb7Var;
        String str;
        int i = sv7.B3;
        bm.r(this.p);
        if (this.l) {
            if (!this.i && !this.j) {
                e7b v = e7b.v(this.q.a, false);
                mj7 s1 = mj7.s1(this.q.a);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.q.a);
                long j = this.h;
                if (v.e && v.n(null, false, false).amount < j) {
                    this.j = true;
                    this.b.f((int) (-this.h), c(), this.g);
                    e7b e7bVar = this.q;
                    e7bVar.g = 0L;
                    sv7.f(e7bVar.a).k(i, new Object[0]);
                    sv7.f(this.q.a).k(sv7.q1, Long.valueOf(bb7.B0(this.b.k)), Integer.valueOf(this.b.f1()), this.b.k.reactions);
                    int i2 = (this.a.a > 0L ? 1 : (this.a.a == 0L ? 0 : -1));
                    gw1 gw1Var = this.c;
                    if (i2 >= 0) {
                        str = tlc.l(gw1Var.getMessagesController().X1(Long.valueOf(this.a.a)));
                    } else {
                        TLRPC.Chat M0 = gw1Var.getMessagesController().M0(Long.valueOf(-this.a.a));
                        if (M0 == null) {
                            str = "";
                        } else {
                            str = M0.title;
                        }
                    }
                    String str2 = str;
                    Context parentActivity = this.c.getParentActivity();
                    if (parentActivity == null) {
                        parentActivity = LaunchActivity.I1;
                    }
                    if (parentActivity == null) {
                        parentActivity = a.b;
                    }
                    new z8b(parentActivity, this.c.getResourceProvider(), j, 5, str2, new b7b(this, j, (byte) 0), 0L).show();
                } else {
                    this.i = true;
                    TLRPC.TL_messages_sendPaidReaction tL_messages_sendPaidReaction = new TLRPC.TL_messages_sendPaidReaction();
                    tL_messages_sendPaidReaction.peer = s1.j1(this.a.a);
                    tL_messages_sendPaidReaction.msg_id = this.a.b;
                    tL_messages_sendPaidReaction.random_id = (Utilities.b.nextLong() & 4294967295L) | (connectionsManager.getCurrentTime() << 32);
                    tL_messages_sendPaidReaction.count = (int) this.h;
                    tL_messages_sendPaidReaction.flags |= 1;
                    long c = c();
                    if (c != 0 && c != glc.h(this.q.a).e()) {
                        if (c == 2666000) {
                            tL_messages_sendPaidReaction.privacy = new TL_stars.paidReactionPrivacyAnonymous();
                        } else {
                            TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                            tL_messages_sendPaidReaction.privacy = paidreactionprivacypeer;
                            paidreactionprivacypeer.peer = s1.j1(c);
                        }
                    } else {
                        tL_messages_sendPaidReaction.privacy = new TL_stars.paidReactionPrivacyDefault();
                    }
                    this.q.L();
                    connectionsManager.sendRequest(tL_messages_sendPaidReaction, new ef7(this, s1, j));
                }
            }
        } else {
            this.j = true;
            this.b.f((int) (-this.h), c(), this.g);
            e7b e7bVar2 = this.q;
            e7bVar2.g -= this.h;
            sv7.f(e7bVar2.a).k(i, new Object[0]);
        }
        this.d.b();
        h5b h5bVar = this.o;
        if (h5bVar != null && (bb7Var = this.b) != null && bb7Var.f1() == h5bVar.c) {
            this.o.c();
        }
        e7b e7bVar3 = this.q;
        if (e7bVar3.B == this) {
            e7bVar3.B = null;
        }
    }

    public final long c() {
        Long l = this.n;
        if (l != null) {
            return l.longValue();
        }
        return this.q.x(this.b);
    }

    public final String d() {
        if (c() == 2666000) {
            return ii6.M0(2131744589, null);
        }
        if (c() != 0 && c() != glc.h(this.q.a).e()) {
            return ii6.a0(null, null, 2131744584, si3.s(c()));
        }
        return ii6.M0(2131744585, null);
    }
}
