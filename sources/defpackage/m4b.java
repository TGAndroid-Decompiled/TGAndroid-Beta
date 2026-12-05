package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class m4b {
    public final h4b a;
    public final e97 b;
    public final bw1 c;
    public final u31 d;
    public final o31 e;
    public final n4b f;
    public final boolean g;
    public long h;
    public long k;
    public boolean l;
    public boolean m;
    public r2b o;
    public final k4b p;
    public final o4b q;
    public boolean i = false;
    public boolean j = false;
    public Long n = null;

    public m4b(o4b o4bVar, h4b h4bVar, e97 e97Var, bw1 bw1Var, boolean z) {
        this.q = o4bVar;
        boolean z2 = false;
        k4b k4bVar = new k4b(this, (byte) 0);
        this.p = k4bVar;
        this.a = h4bVar;
        this.b = e97Var;
        this.c = bw1Var;
        Context q = o4b.q(bw1Var);
        o31 o31Var = new o31(q, bw1Var.Da);
        this.e = o31Var;
        o31Var.a.f(2131624223, 32, 32, null);
        o31Var.b.setText(d());
        s31 s31Var = new s31(bw1Var.Da, q, true, false);
        s31Var.e(ag6.M0(2131744621, null));
        s31Var.b = new k4b(this, (byte) 1);
        ?? n31Var = new n31(q, bw1Var.Da);
        this.f = n31Var;
        n31Var.b = 5000L;
        int i = lvb.xj;
        zv1 zv1Var = bw1Var.Da;
        rla rlaVar = new rla((byte) 13);
        rla rlaVar2 = new rla((byte) 14);
        int P = jwb.P(i, -1, 0, 0.0f, zv1Var);
        rlaVar2.e(P, n31Var);
        dwb w = jwb.w(101, n31Var);
        w.c(i, -1, 0, 0.0f, zv1Var);
        w.n = rlaVar;
        w.o = rlaVar2;
        w.m = false;
        w.g = P;
        s31Var.addView((View) n31Var, j0f.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        s31Var.e.setPadding(pl.M(12.0f), pl.M(8.0f), pl.M(30.0f), pl.M(8.0f));
        o31Var.setButton(s31Var);
        u31 b = c41.b0(bw1Var).b(o31Var, -1);
        this.d = b;
        b.s = false;
        if (z) {
            b.k(true);
            this.m = true;
        }
        b.w = k4bVar;
        this.h = 0L;
        System.currentTimeMillis();
        if (e97Var.k.reactions != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= e97Var.k.reactions.results.size()) {
                    break;
                } else if (e97Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid) {
                    z2 = e97Var.k.reactions.results.get(i2).chosen;
                    break;
                } else {
                    i2++;
                }
            }
        }
        this.g = z2;
    }

    public final void a() {
        o4b o4bVar = this.q;
        int i = o4bVar.a;
        pl.r(this.p);
        this.j = true;
        this.d.b();
        r2b r2bVar = this.o;
        if (r2bVar != null) {
            r2bVar.c();
        }
        boolean z = this.g;
        long c = c();
        e97 e97Var = this.b;
        e97Var.f((int) (-this.h), c, z);
        o4bVar.g -= this.h;
        rt7.f(i).k(rt7.B3, new Object[0]);
        rt7.f(i).k(rt7.q1, Long.valueOf(e97.B0(e97Var.k)), Integer.valueOf(e97Var.f1()), e97Var.k.reactions);
        if (o4bVar.B == this) {
            o4bVar.B = null;
        }
    }

    public final void b() {
        e97 e97Var;
        String str;
        int i = rt7.B3;
        pl.r(this.p);
        if (this.l) {
            if (!this.i && !this.j) {
                o4b v = o4b.v(this.q.a, false);
                kh7 s1 = kh7.s1(this.q.a);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.q.a);
                long j = this.h;
                if (v.e && v.n(null, false, false).amount < j) {
                    this.j = true;
                    this.b.f((int) (-this.h), c(), this.g);
                    o4b o4bVar = this.q;
                    o4bVar.g = 0L;
                    rt7.f(o4bVar.a).k(i, new Object[0]);
                    rt7.f(this.q.a).k(rt7.q1, Long.valueOf(e97.B0(this.b.k)), Integer.valueOf(this.b.f1()), this.b.k.reactions);
                    int i2 = (this.a.a > 0L ? 1 : (this.a.a == 0L ? 0 : -1));
                    bw1 bw1Var = this.c;
                    if (i2 >= 0) {
                        str = bjc.l(bw1Var.getMessagesController().X1(Long.valueOf(this.a.a)));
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
                    new h6b(parentActivity, this.c.getResourceProvider(), j, 5, str2, new l4b(this, j, (byte) 0), 0L).show();
                } else {
                    this.i = true;
                    TLRPC.TL_messages_sendPaidReaction tL_messages_sendPaidReaction = new TLRPC.TL_messages_sendPaidReaction();
                    tL_messages_sendPaidReaction.peer = s1.j1(this.a.a);
                    tL_messages_sendPaidReaction.msg_id = this.a.b;
                    tL_messages_sendPaidReaction.random_id = (Utilities.b.nextLong() & 4294967295L) | (connectionsManager.getCurrentTime() << 32);
                    tL_messages_sendPaidReaction.count = (int) this.h;
                    tL_messages_sendPaidReaction.flags |= 1;
                    long c = c();
                    if (c != 0 && c != nic.h(this.q.a).e()) {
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
                    connectionsManager.sendRequest(tL_messages_sendPaidReaction, new gd7(this, s1, j));
                }
            }
        } else {
            this.j = true;
            this.b.f((int) (-this.h), c(), this.g);
            o4b o4bVar2 = this.q;
            o4bVar2.g -= this.h;
            rt7.f(o4bVar2.a).k(i, new Object[0]);
        }
        this.d.b();
        r2b r2bVar = this.o;
        if (r2bVar != null && (e97Var = this.b) != null && e97Var.f1() == r2bVar.c) {
            this.o.c();
        }
        o4b o4bVar3 = this.q;
        if (o4bVar3.B == this) {
            o4bVar3.B = null;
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
            return ag6.M0(2131744627, null);
        }
        if (c() != 0 && c() != nic.h(this.q.a).e()) {
            return ag6.a0(null, null, 2131744622, uh3.s(c()));
        }
        return ag6.M0(2131744623, null);
    }
}
