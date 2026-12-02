package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class a3b {
    public final v2b a;
    public final t87 b;
    public final bw1 c;
    public final t31 d;
    public final n31 e;
    public final b3b f;
    public final boolean g;
    public long h;
    public long k;
    public boolean l;
    public boolean m;
    public e1b o;
    public final y2b p;
    public final c3b q;
    public boolean i = false;
    public boolean j = false;
    public Long n = null;

    public a3b(c3b c3bVar, v2b v2bVar, t87 t87Var, bw1 bw1Var, boolean z) {
        this.q = c3bVar;
        boolean z2 = false;
        y2b y2bVar = new y2b(this, (byte) 0);
        this.p = y2bVar;
        this.a = v2bVar;
        this.b = t87Var;
        this.c = bw1Var;
        Context q = c3b.q(bw1Var);
        n31 n31Var = new n31(q, bw1Var.Da);
        this.e = n31Var;
        n31Var.a.f(2131624223, 32, 32, null);
        n31Var.b.setText(d());
        r31 r31Var = new r31(bw1Var.Da, q, true, false);
        r31Var.e(pf6.M0(2131744666, null));
        r31Var.b = new y2b(this, (byte) 1);
        ?? m31Var = new m31(q, bw1Var.Da);
        this.f = m31Var;
        m31Var.b = 5000L;
        int i = xtb.xj;
        zv1 zv1Var = bw1Var.Da;
        cqa cqaVar = new cqa((byte) 8);
        cqa cqaVar2 = new cqa((byte) 9);
        int P = vub.P(i, -1, 0, 0.0f, zv1Var);
        cqaVar2.a(P, m31Var);
        pub w = vub.w(101, m31Var);
        w.c(i, -1, 0, 0.0f, zv1Var);
        w.n = cqaVar;
        w.o = cqaVar2;
        w.m = false;
        w.g = P;
        r31Var.addView((View) m31Var, tye.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        r31Var.e.setPadding(ol.M(12.0f), ol.M(8.0f), ol.M(30.0f), ol.M(8.0f));
        n31Var.setButton(r31Var);
        t31 b = b41.b0(bw1Var).b(n31Var, -1);
        this.d = b;
        b.s = false;
        if (z) {
            b.k(true);
            this.m = true;
        }
        b.w = y2bVar;
        this.h = 0L;
        System.currentTimeMillis();
        if (t87Var.k.reactions != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= t87Var.k.reactions.results.size()) {
                    break;
                } else if (t87Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid) {
                    z2 = t87Var.k.reactions.results.get(i2).chosen;
                    break;
                } else {
                    i2++;
                }
            }
        }
        this.g = z2;
    }

    public final void a() {
        c3b c3bVar = this.q;
        int i = c3bVar.a;
        ol.r(this.p);
        this.j = true;
        this.d.b();
        e1b e1bVar = this.o;
        if (e1bVar != null) {
            e1bVar.c();
        }
        boolean z = this.g;
        long c = c();
        t87 t87Var = this.b;
        t87Var.f((int) (-this.h), c, z);
        c3bVar.g -= this.h;
        es7.f(i).k(es7.z3, new Object[0]);
        es7.f(i).k(es7.o1, Long.valueOf(t87.B0(t87Var.k)), Integer.valueOf(t87Var.e1()), t87Var.k.reactions);
        if (c3bVar.B == this) {
            c3bVar.B = null;
        }
    }

    public final void b() {
        t87 t87Var;
        String str;
        int i = es7.z3;
        ol.r(this.p);
        if (this.l) {
            if (!this.i && !this.j) {
                c3b v = c3b.v(this.q.a, false);
                zg7 s1 = zg7.s1(this.q.a);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.q.a);
                long j = this.h;
                if (v.e && v.n(null, false, false).amount < j) {
                    this.j = true;
                    this.b.f((int) (-this.h), c(), this.g);
                    c3b c3bVar = this.q;
                    c3bVar.g = 0L;
                    es7.f(c3bVar.a).k(i, new Object[0]);
                    es7.f(this.q.a).k(es7.o1, Long.valueOf(t87.B0(this.b.k)), Integer.valueOf(this.b.e1()), this.b.k.reactions);
                    int i2 = (this.a.a > 0L ? 1 : (this.a.a == 0L ? 0 : -1));
                    bw1 bw1Var = this.c;
                    if (i2 >= 0) {
                        str = mhc.l(bw1Var.getMessagesController().X1(Long.valueOf(this.a.a)));
                    } else {
                        TLRPC.Chat M0 = bw1Var.getMessagesController().M0(Long.valueOf(-this.a.a));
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
                    new v4b(parentActivity, this.c.getResourceProvider(), j, 5, str2, new z2b(this, j, (byte) 0), 0L).show();
                } else {
                    this.i = true;
                    TLRPC.TL_messages_sendPaidReaction tL_messages_sendPaidReaction = new TLRPC.TL_messages_sendPaidReaction();
                    tL_messages_sendPaidReaction.peer = s1.j1(this.a.a);
                    tL_messages_sendPaidReaction.msg_id = this.a.b;
                    tL_messages_sendPaidReaction.random_id = (Utilities.b.nextLong() & 4294967295L) | (connectionsManager.getCurrentTime() << 32);
                    tL_messages_sendPaidReaction.count = (int) this.h;
                    tL_messages_sendPaidReaction.flags |= 1;
                    long c = c();
                    if (c != 0 && c != ygc.h(this.q.a).e()) {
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
                    connectionsManager.sendRequest(tL_messages_sendPaidReaction, new sc7(this, s1, j));
                }
            }
        } else {
            this.j = true;
            this.b.f((int) (-this.h), c(), this.g);
            c3b c3bVar2 = this.q;
            c3bVar2.g -= this.h;
            es7.f(c3bVar2.a).k(i, new Object[0]);
        }
        this.d.b();
        e1b e1bVar = this.o;
        if (e1bVar != null && (t87Var = this.b) != null && t87Var.e1() == e1bVar.c) {
            this.o.c();
        }
        c3b c3bVar3 = this.q;
        if (c3bVar3.B == this) {
            c3bVar3.B = null;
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
            return pf6.M0(2131744672, null);
        }
        if (c() != 0 && c() != ygc.h(this.q.a).e()) {
            return pf6.a0(null, null, 2131744667, uh3.s(c()));
        }
        return pf6.M0(2131744668, null);
    }
}
