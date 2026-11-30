package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class c1b {
    public final x0b a;
    public final a77 b;
    public final cv1 c;
    public final w21 d;
    public final q21 e;
    public final d1b f;
    public final boolean g;
    public long h;
    public long k;
    public boolean l;
    public boolean m;
    public gza o;
    public final a1b p;
    public final e1b q;
    public boolean i = false;
    public boolean j = false;
    public Long n = null;

    public c1b(e1b e1bVar, x0b x0bVar, a77 a77Var, cv1 cv1Var, boolean z) {
        this.q = e1bVar;
        boolean z2 = false;
        a1b a1bVar = new a1b(this, (byte) 0);
        this.p = a1bVar;
        this.a = x0bVar;
        this.b = a77Var;
        this.c = cv1Var;
        Context q = e1b.q(cv1Var);
        q21 q21Var = new q21(q, cv1Var.Da);
        this.e = q21Var;
        q21Var.a.f(2131624223, 32, 32, null);
        q21Var.b.setText(d());
        u21 u21Var = new u21(cv1Var.Da, q, true, false);
        u21Var.e(xd6.M0(2131744672, null));
        u21Var.b = new a1b(this, (byte) 1);
        ?? p21Var = new p21(q, cv1Var.Da);
        this.f = p21Var;
        p21Var.b = 5000L;
        int i = xrb.xj;
        av1 av1Var = cv1Var.Da;
        qja qjaVar = new qja((byte) 9);
        qja qjaVar2 = new qja((byte) 10);
        int P = vsb.P(i, -1, 0, 0.0f, av1Var);
        qjaVar2.a(P, p21Var);
        psb w = vsb.w(101, p21Var);
        w.c(i, -1, 0, 0.0f, av1Var);
        w.n = qjaVar;
        w.o = qjaVar2;
        w.m = false;
        w.g = P;
        u21Var.addView((View) p21Var, rwe.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        u21Var.e.setPadding(hl.M(12.0f), hl.M(8.0f), hl.M(30.0f), hl.M(8.0f));
        q21Var.setButton(u21Var);
        w21 b = e31.b0(cv1Var).b(q21Var, -1);
        this.d = b;
        b.s = false;
        if (z) {
            b.k(true);
            this.m = true;
        }
        b.w = a1bVar;
        this.h = 0L;
        System.currentTimeMillis();
        if (a77Var.k.reactions != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= a77Var.k.reactions.results.size()) {
                    break;
                } else if (a77Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid) {
                    z2 = a77Var.k.reactions.results.get(i2).chosen;
                    break;
                } else {
                    i2++;
                }
            }
        }
        this.g = z2;
    }

    public final void a() {
        e1b e1bVar = this.q;
        int i = e1bVar.a;
        hl.r(this.p);
        this.j = true;
        this.d.b();
        gza gzaVar = this.o;
        if (gzaVar != null) {
            gzaVar.c();
        }
        boolean z = this.g;
        long c = c();
        a77 a77Var = this.b;
        a77Var.f((int) (-this.h), c, z);
        e1bVar.g -= this.h;
        lq7.f(i).k(lq7.z3, new Object[0]);
        lq7.f(i).k(lq7.o1, Long.valueOf(a77.B0(a77Var.k)), Integer.valueOf(a77Var.e1()), a77Var.k.reactions);
        if (e1bVar.B == this) {
            e1bVar.B = null;
        }
    }

    public final void b() {
        a77 a77Var;
        String str;
        int i = lq7.z3;
        hl.r(this.p);
        if (this.l) {
            if (!this.i && !this.j) {
                e1b v = e1b.v(this.q.a, false);
                ef7 s1 = ef7.s1(this.q.a);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.q.a);
                long j = this.h;
                if (v.e && v.n(null, false, false).amount < j) {
                    this.j = true;
                    this.b.f((int) (-this.h), c(), this.g);
                    e1b e1bVar = this.q;
                    e1bVar.g = 0L;
                    lq7.f(e1bVar.a).k(i, new Object[0]);
                    lq7.f(this.q.a).k(lq7.o1, Long.valueOf(a77.B0(this.b.k)), Integer.valueOf(this.b.e1()), this.b.k.reactions);
                    int i2 = (this.a.a > 0L ? 1 : (this.a.a == 0L ? 0 : -1));
                    cv1 cv1Var = this.c;
                    if (i2 >= 0) {
                        str = jfc.l(cv1Var.getMessagesController().X1(Long.valueOf(this.a.a)));
                    } else {
                        TLRPC.Chat M0 = cv1Var.getMessagesController().M0(Long.valueOf(-this.a.a));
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
                    new x2b(parentActivity, this.c.getResourceProvider(), j, 5, str2, new b1b(this, j, (byte) 0), 0L).show();
                } else {
                    this.i = true;
                    TLRPC.TL_messages_sendPaidReaction tL_messages_sendPaidReaction = new TLRPC.TL_messages_sendPaidReaction();
                    tL_messages_sendPaidReaction.peer = s1.j1(this.a.a);
                    tL_messages_sendPaidReaction.msg_id = this.a.b;
                    tL_messages_sendPaidReaction.random_id = (Utilities.b.nextLong() & 4294967295L) | (connectionsManager.getCurrentTime() << 32);
                    tL_messages_sendPaidReaction.count = (int) this.h;
                    tL_messages_sendPaidReaction.flags |= 1;
                    long c = c();
                    if (c != 0 && c != wec.h(this.q.a).e()) {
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
                    connectionsManager.sendRequest(tL_messages_sendPaidReaction, new za7(this, s1, j));
                }
            }
        } else {
            this.j = true;
            this.b.f((int) (-this.h), c(), this.g);
            e1b e1bVar2 = this.q;
            e1bVar2.g -= this.h;
            lq7.f(e1bVar2.a).k(i, new Object[0]);
        }
        this.d.b();
        gza gzaVar = this.o;
        if (gzaVar != null && (a77Var = this.b) != null && a77Var.e1() == gzaVar.c) {
            this.o.c();
        }
        e1b e1bVar3 = this.q;
        if (e1bVar3.B == this) {
            e1bVar3.B = null;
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
            return xd6.M0(2131744678, null);
        }
        if (c() != 0 && c() != wec.h(this.q.a).e()) {
            return xd6.a0(null, null, 2131744673, ig3.s(c()));
        }
        return xd6.M0(2131744674, null);
    }
}
