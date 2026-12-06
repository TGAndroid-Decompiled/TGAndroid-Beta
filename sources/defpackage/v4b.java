package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class v4b {
    public final q4b a;
    public final k97 b;
    public final gw1 c;
    public final z31 d;
    public final t31 e;
    public final w4b f;
    public final boolean g;
    public long h;
    public long k;
    public boolean l;
    public boolean m;
    public a3b o;
    public final t4b p;
    public final x4b q;
    public boolean i = false;
    public boolean j = false;
    public Long n = null;

    public v4b(x4b x4bVar, q4b q4bVar, k97 k97Var, gw1 gw1Var, boolean z) {
        this.q = x4bVar;
        boolean z2 = false;
        t4b t4bVar = new t4b(this, (byte) 0);
        this.p = t4bVar;
        this.a = q4bVar;
        this.b = k97Var;
        this.c = gw1Var;
        Context q = x4b.q(gw1Var);
        t31 t31Var = new t31(q, gw1Var.Da);
        this.e = t31Var;
        t31Var.a.f(2131624224, 32, 32, null);
        t31Var.b.setText(d());
        x31 x31Var = new x31(gw1Var.Da, q, true, false);
        x31Var.e(fg6.M0(2131744622, null));
        x31Var.b = new t4b(this, (byte) 1);
        ?? s31Var = new s31(q, gw1Var.Da);
        this.f = s31Var;
        s31Var.b = 5000L;
        int i = svb.vj;
        ew1 ew1Var = gw1Var.Da;
        dma dmaVar = new dma((byte) 12);
        dma dmaVar2 = new dma((byte) 13);
        int P = qwb.P(i, -1, 0, 0.0f, ew1Var);
        dmaVar2.e(P, s31Var);
        kwb w = qwb.w(101, s31Var);
        w.c(i, -1, 0, 0.0f, ew1Var);
        w.n = dmaVar;
        w.o = dmaVar2;
        w.m = false;
        w.g = P;
        x31Var.addView((View) s31Var, n0f.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        x31Var.e.setPadding(ul.M(12.0f), ul.M(8.0f), ul.M(30.0f), ul.M(8.0f));
        t31Var.setButton(x31Var);
        z31 b = h41.b0(gw1Var).b(t31Var, -1);
        this.d = b;
        b.s = false;
        if (z) {
            b.k(true);
            this.m = true;
        }
        b.w = t4bVar;
        this.h = 0L;
        System.currentTimeMillis();
        if (k97Var.k.reactions != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= k97Var.k.reactions.results.size()) {
                    break;
                } else if (k97Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid) {
                    z2 = k97Var.k.reactions.results.get(i2).chosen;
                    break;
                } else {
                    i2++;
                }
            }
        }
        this.g = z2;
    }

    public final void a() {
        x4b x4bVar = this.q;
        int i = x4bVar.a;
        ul.r(this.p);
        this.j = true;
        this.d.b();
        a3b a3bVar = this.o;
        if (a3bVar != null) {
            a3bVar.c();
        }
        boolean z = this.g;
        long c = c();
        k97 k97Var = this.b;
        k97Var.f((int) (-this.h), c, z);
        x4bVar.g -= this.h;
        yt7.f(i).k(yt7.B3, new Object[0]);
        yt7.f(i).k(yt7.q1, Long.valueOf(k97.B0(k97Var.k)), Integer.valueOf(k97Var.f1()), k97Var.k.reactions);
        if (x4bVar.B == this) {
            x4bVar.B = null;
        }
    }

    public final void b() {
        k97 k97Var;
        String str;
        int i = yt7.B3;
        ul.r(this.p);
        if (this.l) {
            if (!this.i && !this.j) {
                x4b v = x4b.v(this.q.a, false);
                qh7 s1 = qh7.s1(this.q.a);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.q.a);
                long j = this.h;
                if (v.e && v.n(null, false, false).amount < j) {
                    this.j = true;
                    this.b.f((int) (-this.h), c(), this.g);
                    x4b x4bVar = this.q;
                    x4bVar.g = 0L;
                    yt7.f(x4bVar.a).k(i, new Object[0]);
                    yt7.f(this.q.a).k(yt7.q1, Long.valueOf(k97.B0(this.b.k)), Integer.valueOf(this.b.f1()), this.b.k.reactions);
                    int i2 = (this.a.a > 0L ? 1 : (this.a.a == 0L ? 0 : -1));
                    gw1 gw1Var = this.c;
                    if (i2 >= 0) {
                        str = ijc.l(gw1Var.getMessagesController().X1(Long.valueOf(this.a.a)));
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
                        parentActivity = LaunchActivity.H1;
                    }
                    if (parentActivity == null) {
                        parentActivity = a.b;
                    }
                    new q6b(parentActivity, this.c.getResourceProvider(), j, 5, str2, new u4b(this, j, (byte) 0), 0L).show();
                } else {
                    this.i = true;
                    TLRPC.TL_messages_sendPaidReaction tL_messages_sendPaidReaction = new TLRPC.TL_messages_sendPaidReaction();
                    tL_messages_sendPaidReaction.peer = s1.j1(this.a.a);
                    tL_messages_sendPaidReaction.msg_id = this.a.b;
                    tL_messages_sendPaidReaction.random_id = (Utilities.b.nextLong() & 4294967295L) | (connectionsManager.getCurrentTime() << 32);
                    tL_messages_sendPaidReaction.count = (int) this.h;
                    tL_messages_sendPaidReaction.flags |= 1;
                    long c = c();
                    if (c != 0 && c != uic.h(this.q.a).e()) {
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
                    connectionsManager.sendRequest(tL_messages_sendPaidReaction, new jd7(this, s1, j));
                }
            }
        } else {
            this.j = true;
            this.b.f((int) (-this.h), c(), this.g);
            x4b x4bVar2 = this.q;
            x4bVar2.g -= this.h;
            yt7.f(x4bVar2.a).k(i, new Object[0]);
        }
        this.d.b();
        a3b a3bVar = this.o;
        if (a3bVar != null && (k97Var = this.b) != null && k97Var.f1() == a3bVar.c) {
            this.o.c();
        }
        x4b x4bVar3 = this.q;
        if (x4bVar3.B == this) {
            x4bVar3.B = null;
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
            return fg6.M0(2131744628, null);
        }
        if (c() != 0 && c() != uic.h(this.q.a).e()) {
            return fg6.a0(null, null, 2131744623, ai3.s(c()));
        }
        return fg6.M0(2131744624, null);
    }
}
