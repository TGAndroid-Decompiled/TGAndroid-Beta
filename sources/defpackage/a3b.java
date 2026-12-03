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
    public final u87 b;
    public final cw1 c;
    public final u31 d;
    public final o31 e;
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

    public a3b(c3b c3bVar, v2b v2bVar, u87 u87Var, cw1 cw1Var, boolean z) {
        this.q = c3bVar;
        boolean z2 = false;
        y2b y2bVar = new y2b(this, (byte) 0);
        this.p = y2bVar;
        this.a = v2bVar;
        this.b = u87Var;
        this.c = cw1Var;
        Context q = c3b.q(cw1Var);
        o31 o31Var = new o31(q, cw1Var.Da);
        this.e = o31Var;
        o31Var.a.f(2131624223, 32, 32, null);
        o31Var.b.setText(d());
        s31 s31Var = new s31(cw1Var.Da, q, true, false);
        s31Var.e(qf6.M0(2131744663, null));
        s31Var.b = new y2b(this, (byte) 1);
        ?? n31Var = new n31(q, cw1Var.Da);
        this.f = n31Var;
        n31Var.b = 5000L;
        int i = wtb.xj;
        aw1 aw1Var = cw1Var.Da;
        cqa cqaVar = new cqa((byte) 8);
        cqa cqaVar2 = new cqa((byte) 9);
        int P = uub.P(i, -1, 0, 0.0f, aw1Var);
        cqaVar2.a(P, n31Var);
        oub w = uub.w(101, n31Var);
        w.c(i, -1, 0, 0.0f, aw1Var);
        w.n = cqaVar;
        w.o = cqaVar2;
        w.m = false;
        w.g = P;
        s31Var.addView((View) n31Var, sye.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        s31Var.e.setPadding(pl.M(12.0f), pl.M(8.0f), pl.M(30.0f), pl.M(8.0f));
        o31Var.setButton(s31Var);
        u31 b = c41.b0(cw1Var).b(o31Var, -1);
        this.d = b;
        b.s = false;
        if (z) {
            b.k(true);
            this.m = true;
        }
        b.w = y2bVar;
        this.h = 0L;
        System.currentTimeMillis();
        if (u87Var.k.reactions != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= u87Var.k.reactions.results.size()) {
                    break;
                } else if (u87Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid) {
                    z2 = u87Var.k.reactions.results.get(i2).chosen;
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
        pl.r(this.p);
        this.j = true;
        this.d.b();
        e1b e1bVar = this.o;
        if (e1bVar != null) {
            e1bVar.c();
        }
        boolean z = this.g;
        long c = c();
        u87 u87Var = this.b;
        u87Var.f((int) (-this.h), c, z);
        c3bVar.g -= this.h;
        es7.f(i).k(es7.z3, new Object[0]);
        es7.f(i).k(es7.o1, Long.valueOf(u87.B0(u87Var.k)), Integer.valueOf(u87Var.f1()), u87Var.k.reactions);
        if (c3bVar.B == this) {
            c3bVar.B = null;
        }
    }

    public final void b() {
        u87 u87Var;
        String str;
        int i = es7.z3;
        pl.r(this.p);
        if (this.l) {
            if (!this.i && !this.j) {
                c3b v = c3b.v(this.q.a, false);
                ah7 s1 = ah7.s1(this.q.a);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.q.a);
                long j = this.h;
                if (v.e && v.n(null, false, false).amount < j) {
                    this.j = true;
                    this.b.f((int) (-this.h), c(), this.g);
                    c3b c3bVar = this.q;
                    c3bVar.g = 0L;
                    es7.f(c3bVar.a).k(i, new Object[0]);
                    es7.f(this.q.a).k(es7.o1, Long.valueOf(u87.B0(this.b.k)), Integer.valueOf(this.b.f1()), this.b.k.reactions);
                    int i2 = (this.a.a > 0L ? 1 : (this.a.a == 0L ? 0 : -1));
                    cw1 cw1Var = this.c;
                    if (i2 >= 0) {
                        str = mhc.l(cw1Var.getMessagesController().X1(Long.valueOf(this.a.a)));
                    } else {
                        TLRPC.Chat M0 = cw1Var.getMessagesController().M0(Long.valueOf(-this.a.a));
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
                    connectionsManager.sendRequest(tL_messages_sendPaidReaction, new qc7(this, s1, j));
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
        if (e1bVar != null && (u87Var = this.b) != null && u87Var.f1() == e1bVar.c) {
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
            return qf6.M0(2131744669, null);
        }
        if (c() != 0 && c() != ygc.h(this.q.a).e()) {
            return qf6.a0(null, null, 2131744664, vh3.s(c()));
        }
        return qf6.M0(2131744665, null);
    }
}
