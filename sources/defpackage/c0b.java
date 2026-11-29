package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class c0b {
    public final xza a;
    public final s67 b;
    public final zv1 c;
    public final v31 d;
    public final p31 e;
    public final d0b f;
    public final boolean g;
    public long h;
    public long k;
    public boolean l;
    public boolean m;
    public gya o;
    public final a0b p;
    public final e0b q;
    public boolean i = false;
    public boolean j = false;
    public Long n = null;

    public c0b(e0b e0bVar, xza xzaVar, s67 s67Var, zv1 zv1Var, boolean z) {
        this.q = e0bVar;
        boolean z2 = false;
        a0b a0bVar = new a0b(this, (byte) 0);
        this.p = a0bVar;
        this.a = xzaVar;
        this.b = s67Var;
        this.c = zv1Var;
        Context q = e0b.q(zv1Var);
        p31 p31Var = new p31(q, zv1Var.Ca);
        this.e = p31Var;
        p31Var.a.f(2131624221, 32, 32, null);
        p31Var.b.setText(d());
        t31 t31Var = new t31(zv1Var.Ca, q, true, false);
        t31Var.e(nd6.M0(2131744648, null));
        t31Var.b = new a0b(this, (byte) 1);
        ?? o31Var = new o31(q, zv1Var.Ca);
        this.f = o31Var;
        o31Var.b = 5000L;
        int i = brb.xj;
        xv1 xv1Var = zv1Var.Ca;
        vpa vpaVar = new vpa((byte) 4);
        vpa vpaVar2 = new vpa((byte) 5);
        int P = asb.P(i, -1, 0, 0.0f, xv1Var);
        vpaVar2.a(P, o31Var);
        urb w = asb.w(101, o31Var);
        w.c(i, -1, 0, 0.0f, xv1Var);
        w.n = vpaVar;
        w.o = vpaVar2;
        w.m = false;
        w.g = P;
        t31Var.addView((View) o31Var, dve.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        t31Var.e.setPadding(hm.L(12.0f), hm.L(8.0f), hm.L(30.0f), hm.L(8.0f));
        p31Var.setButton(t31Var);
        v31 b = d41.b0(zv1Var).b(p31Var, -1);
        this.d = b;
        b.s = false;
        if (z) {
            b.k(true);
            this.m = true;
        }
        b.w = a0bVar;
        this.h = 0L;
        System.currentTimeMillis();
        if (s67Var.k.reactions != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= s67Var.k.reactions.results.size()) {
                    break;
                } else if (s67Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid) {
                    z2 = s67Var.k.reactions.results.get(i2).chosen;
                    break;
                } else {
                    i2++;
                }
            }
        }
        this.g = z2;
    }

    public final void a() {
        e0b e0bVar = this.q;
        int i = e0bVar.a;
        hm.r(this.p);
        this.j = true;
        this.d.b();
        gya gyaVar = this.o;
        if (gyaVar != null) {
            gyaVar.c();
        }
        boolean z = this.g;
        long c = c();
        s67 s67Var = this.b;
        s67Var.f((int) (-this.h), c, z);
        e0bVar.g -= this.h;
        op7.f(i).k(op7.z3, new Object[0]);
        op7.f(i).k(op7.o1, Long.valueOf(s67.B0(s67Var.k)), Integer.valueOf(s67Var.e1()), s67Var.k.reactions);
        if (e0bVar.B == this) {
            e0bVar.B = null;
        }
    }

    public final void b() {
        s67 s67Var;
        String str;
        int i = op7.z3;
        hm.r(this.p);
        if (this.l) {
            if (!this.i && !this.j) {
                e0b v = e0b.v(this.q.a, false);
                ye7 t1 = ye7.t1(this.q.a);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.q.a);
                long j = this.h;
                if (v.e && v.n(null, false, false).amount < j) {
                    this.j = true;
                    this.b.f((int) (-this.h), c(), this.g);
                    e0b e0bVar = this.q;
                    e0bVar.g = 0L;
                    op7.f(e0bVar.a).k(i, new Object[0]);
                    op7.f(this.q.a).k(op7.o1, Long.valueOf(s67.B0(this.b.k)), Integer.valueOf(this.b.e1()), this.b.k.reactions);
                    int i2 = (this.a.a > 0L ? 1 : (this.a.a == 0L ? 0 : -1));
                    zv1 zv1Var = this.c;
                    if (i2 >= 0) {
                        str = nec.l(zv1Var.getMessagesController().Y1(Long.valueOf(this.a.a)));
                    } else {
                        TLRPC.Chat N0 = zv1Var.getMessagesController().N0(Long.valueOf(-this.a.a));
                        if (N0 == null) {
                            str = "";
                        } else {
                            str = N0.title;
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
                    new x1b(parentActivity, this.c.getResourceProvider(), j, 5, str2, new b0b(this, j, (byte) 0), 0L).show();
                } else {
                    this.i = true;
                    TLRPC.TL_messages_sendPaidReaction tL_messages_sendPaidReaction = new TLRPC.TL_messages_sendPaidReaction();
                    tL_messages_sendPaidReaction.peer = t1.k1(this.a.a);
                    tL_messages_sendPaidReaction.msg_id = this.a.b;
                    tL_messages_sendPaidReaction.random_id = (Utilities.b.nextLong() & 4294967295L) | (connectionsManager.getCurrentTime() << 32);
                    tL_messages_sendPaidReaction.count = (int) this.h;
                    tL_messages_sendPaidReaction.flags |= 1;
                    long c = c();
                    if (c != 0 && c != aec.h(this.q.a).e()) {
                        if (c == 2666000) {
                            tL_messages_sendPaidReaction.privacy = new TL_stars.paidReactionPrivacyAnonymous();
                        } else {
                            TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                            tL_messages_sendPaidReaction.privacy = paidreactionprivacypeer;
                            paidreactionprivacypeer.peer = t1.k1(c);
                        }
                    } else {
                        tL_messages_sendPaidReaction.privacy = new TL_stars.paidReactionPrivacyDefault();
                    }
                    this.q.L();
                    connectionsManager.sendRequest(tL_messages_sendPaidReaction, new ta7(this, t1, j));
                }
            }
        } else {
            this.j = true;
            this.b.f((int) (-this.h), c(), this.g);
            e0b e0bVar2 = this.q;
            e0bVar2.g -= this.h;
            op7.f(e0bVar2.a).k(i, new Object[0]);
        }
        this.d.b();
        gya gyaVar = this.o;
        if (gyaVar != null && (s67Var = this.b) != null && s67Var.e1() == gyaVar.c) {
            this.o.c();
        }
        e0b e0bVar3 = this.q;
        if (e0bVar3.B == this) {
            e0bVar3.B = null;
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
            return nd6.M0(2131744654, null);
        }
        if (c() != 0 && c() != aec.h(this.q.a).e()) {
            return nd6.a0(null, null, 2131744649, fh3.s(c()));
        }
        return nd6.M0(2131744650, null);
    }
}
