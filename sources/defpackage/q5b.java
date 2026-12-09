package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class q5b {
    public final l5b a;
    public final pa7 b;
    public final kw1 c;
    public final e41 d;
    public final y31 e;
    public final r5b f;
    public final boolean g;
    public long h;
    public long k;
    public boolean l;
    public boolean m;
    public v3b o;
    public final o5b p;
    public final s5b q;
    public boolean i = false;
    public boolean j = false;
    public Long n = null;

    public q5b(s5b s5bVar, l5b l5bVar, pa7 pa7Var, kw1 kw1Var, boolean z) {
        this.q = s5bVar;
        boolean z2 = false;
        o5b o5bVar = new o5b(this, (byte) 0);
        this.p = o5bVar;
        this.a = l5bVar;
        this.b = pa7Var;
        this.c = kw1Var;
        Context q = s5b.q(kw1Var);
        y31 y31Var = new y31(q, kw1Var.Da);
        this.e = y31Var;
        y31Var.a.f(2131624224, 32, 32, null);
        y31Var.b.setText(d());
        c41 c41Var = new c41(kw1Var.Da, q, true, false);
        c41Var.e(kh6.M0(2131744613, null));
        c41Var.b = new o5b(this, (byte) 1);
        ?? x31Var = new x31(q, kw1Var.Da);
        this.f = x31Var;
        x31Var.b = 5000L;
        int i = nwb.vj;
        iw1 iw1Var = kw1Var.Da;
        zma zmaVar = new zma((byte) 12);
        zma zmaVar2 = new zma((byte) 13);
        int P = lxb.P(i, -1, 0, 0.0f, iw1Var);
        zmaVar2.c(P, x31Var);
        fxb w = lxb.w(101, x31Var);
        w.c(i, -1, 0, 0.0f, iw1Var);
        w.n = zmaVar;
        w.o = zmaVar2;
        w.m = false;
        w.g = P;
        c41Var.addView((View) x31Var, k1f.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        c41Var.e.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(30.0f), bm.M(8.0f));
        y31Var.setButton(c41Var);
        e41 b = m41.b0(kw1Var).b(y31Var, -1);
        this.d = b;
        b.s = false;
        if (z) {
            b.k(true);
            this.m = true;
        }
        b.w = o5bVar;
        this.h = 0L;
        System.currentTimeMillis();
        if (pa7Var.k.reactions != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= pa7Var.k.reactions.results.size()) {
                    break;
                } else if (pa7Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid) {
                    z2 = pa7Var.k.reactions.results.get(i2).chosen;
                    break;
                } else {
                    i2++;
                }
            }
        }
        this.g = z2;
    }

    public final void a() {
        s5b s5bVar = this.q;
        int i = s5bVar.a;
        bm.r(this.p);
        this.j = true;
        this.d.b();
        v3b v3bVar = this.o;
        if (v3bVar != null) {
            v3bVar.c();
        }
        boolean z = this.g;
        long c = c();
        pa7 pa7Var = this.b;
        pa7Var.f((int) (-this.h), c, z);
        s5bVar.g -= this.h;
        dv7.f(i).k(dv7.B3, new Object[0]);
        dv7.f(i).k(dv7.q1, Long.valueOf(pa7.B0(pa7Var.k)), Integer.valueOf(pa7Var.f1()), pa7Var.k.reactions);
        if (s5bVar.B == this) {
            s5bVar.B = null;
        }
    }

    public final void b() {
        pa7 pa7Var;
        String str;
        int i = dv7.B3;
        bm.r(this.p);
        if (this.l) {
            if (!this.i && !this.j) {
                s5b v = s5b.v(this.q.a, false);
                xi7 s1 = xi7.s1(this.q.a);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.q.a);
                long j = this.h;
                if (v.e && v.n(null, false, false).amount < j) {
                    this.j = true;
                    this.b.f((int) (-this.h), c(), this.g);
                    s5b s5bVar = this.q;
                    s5bVar.g = 0L;
                    dv7.f(s5bVar.a).k(i, new Object[0]);
                    dv7.f(this.q.a).k(dv7.q1, Long.valueOf(pa7.B0(this.b.k)), Integer.valueOf(this.b.f1()), this.b.k.reactions);
                    int i2 = (this.a.a > 0L ? 1 : (this.a.a == 0L ? 0 : -1));
                    kw1 kw1Var = this.c;
                    if (i2 >= 0) {
                        str = bkc.l(kw1Var.getMessagesController().X1(Long.valueOf(this.a.a)));
                    } else {
                        TLRPC.Chat M0 = kw1Var.getMessagesController().M0(Long.valueOf(-this.a.a));
                        if (M0 == null) {
                            str = "";
                        } else {
                            str = M0.title;
                        }
                    }
                    String str2 = str;
                    Context parentActivity = this.c.getParentActivity();
                    if (parentActivity == null) {
                        parentActivity = LaunchActivity.H1;
                    }
                    if (parentActivity == null) {
                        parentActivity = a.b;
                    }
                    new m7b(parentActivity, this.c.getResourceProvider(), j, 5, str2, new p5b(this, j, (byte) 0), 0L).show();
                } else {
                    this.i = true;
                    TLRPC.TL_messages_sendPaidReaction tL_messages_sendPaidReaction = new TLRPC.TL_messages_sendPaidReaction();
                    tL_messages_sendPaidReaction.peer = s1.j1(this.a.a);
                    tL_messages_sendPaidReaction.msg_id = this.a.b;
                    tL_messages_sendPaidReaction.random_id = (Utilities.b.nextLong() & 4294967295L) | (connectionsManager.getCurrentTime() << 32);
                    tL_messages_sendPaidReaction.count = (int) this.h;
                    tL_messages_sendPaidReaction.flags |= 1;
                    long c = c();
                    if (c != 0 && c != njc.h(this.q.a).e()) {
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
                    connectionsManager.sendRequest(tL_messages_sendPaidReaction, new pe7(this, s1, j));
                }
            }
        } else {
            this.j = true;
            this.b.f((int) (-this.h), c(), this.g);
            s5b s5bVar2 = this.q;
            s5bVar2.g -= this.h;
            dv7.f(s5bVar2.a).k(i, new Object[0]);
        }
        this.d.b();
        v3b v3bVar = this.o;
        if (v3bVar != null && (pa7Var = this.b) != null && pa7Var.f1() == v3bVar.c) {
            this.o.c();
        }
        s5b s5bVar3 = this.q;
        if (s5bVar3.B == this) {
            s5bVar3.B = null;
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
            return kh6.M0(2131744619, null);
        }
        if (c() != 0 && c() != njc.h(this.q.a).e()) {
            return kh6.a0(null, null, 2131744614, gi3.s(c()));
        }
        return kh6.M0(2131744615, null);
    }
}
