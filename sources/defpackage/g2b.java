package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class g2b {
    public final b2b a;
    public final a87 b;
    public final ov1 c;
    public final h31 d;
    public final b31 e;
    public final h2b f;
    public final boolean g;
    public long h;
    public long k;
    public boolean l;
    public boolean m;
    public k0b o;
    public final e2b p;
    public final i2b q;
    public boolean i = false;
    public boolean j = false;
    public Long n = null;

    public g2b(i2b i2bVar, b2b b2bVar, a87 a87Var, ov1 ov1Var, boolean z) {
        this.q = i2bVar;
        boolean z2 = false;
        e2b e2bVar = new e2b(this, (byte) 0);
        this.p = e2bVar;
        this.a = b2bVar;
        this.b = a87Var;
        this.c = ov1Var;
        Context q = i2b.q(ov1Var);
        b31 b31Var = new b31(q, ov1Var.Da);
        this.e = b31Var;
        b31Var.a.f(2131624223, 32, 32, null);
        b31Var.b.setText(d());
        f31 f31Var = new f31(ov1Var.Da, q, true, false);
        f31Var.e(ve6.M0(2131744672, null));
        f31Var.b = new e2b(this, (byte) 1);
        ?? a31Var = new a31(q, ov1Var.Da);
        this.f = a31Var;
        a31Var.b = 5000L;
        int i = ctb.xj;
        mv1 mv1Var = ov1Var.Da;
        vka vkaVar = new vka((byte) 9);
        vka vkaVar2 = new vka((byte) 10);
        int P = aub.P(i, -1, 0, 0.0f, mv1Var);
        vkaVar2.a(P, a31Var);
        utb w = aub.w(101, a31Var);
        w.c(i, -1, 0, 0.0f, mv1Var);
        w.n = vkaVar;
        w.o = vkaVar2;
        w.m = false;
        w.g = P;
        f31Var.addView((View) a31Var, uxe.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        f31Var.e.setPadding(gl.M(12.0f), gl.M(8.0f), gl.M(30.0f), gl.M(8.0f));
        b31Var.setButton(f31Var);
        h31 b = p31.b0(ov1Var).b(b31Var, -1);
        this.d = b;
        b.s = false;
        if (z) {
            b.k(true);
            this.m = true;
        }
        b.w = e2bVar;
        this.h = 0L;
        System.currentTimeMillis();
        if (a87Var.k.reactions != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= a87Var.k.reactions.results.size()) {
                    break;
                } else if (a87Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid) {
                    z2 = a87Var.k.reactions.results.get(i2).chosen;
                    break;
                } else {
                    i2++;
                }
            }
        }
        this.g = z2;
    }

    public final void a() {
        i2b i2bVar = this.q;
        int i = i2bVar.a;
        gl.r(this.p);
        this.j = true;
        this.d.b();
        k0b k0bVar = this.o;
        if (k0bVar != null) {
            k0bVar.c();
        }
        boolean z = this.g;
        long c = c();
        a87 a87Var = this.b;
        a87Var.f((int) (-this.h), c, z);
        i2bVar.g -= this.h;
        nr7.f(i).k(nr7.z3, new Object[0]);
        nr7.f(i).k(nr7.o1, Long.valueOf(a87.B0(a87Var.k)), Integer.valueOf(a87Var.e1()), a87Var.k.reactions);
        if (i2bVar.B == this) {
            i2bVar.B = null;
        }
    }

    public final void b() {
        a87 a87Var;
        String str;
        int i = nr7.z3;
        gl.r(this.p);
        if (this.l) {
            if (!this.i && !this.j) {
                i2b v = i2b.v(this.q.a, false);
                fg7 s1 = fg7.s1(this.q.a);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.q.a);
                long j = this.h;
                if (v.e && v.n(null, false, false).amount < j) {
                    this.j = true;
                    this.b.f((int) (-this.h), c(), this.g);
                    i2b i2bVar = this.q;
                    i2bVar.g = 0L;
                    nr7.f(i2bVar.a).k(i, new Object[0]);
                    nr7.f(this.q.a).k(nr7.o1, Long.valueOf(a87.B0(this.b.k)), Integer.valueOf(this.b.e1()), this.b.k.reactions);
                    int i2 = (this.a.a > 0L ? 1 : (this.a.a == 0L ? 0 : -1));
                    ov1 ov1Var = this.c;
                    if (i2 >= 0) {
                        str = ogc.l(ov1Var.getMessagesController().X1(Long.valueOf(this.a.a)));
                    } else {
                        TLRPC.Chat M0 = ov1Var.getMessagesController().M0(Long.valueOf(-this.a.a));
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
                    new b4b(parentActivity, this.c.getResourceProvider(), j, 5, str2, new f2b(this, j, (byte) 0), 0L).show();
                } else {
                    this.i = true;
                    TLRPC.TL_messages_sendPaidReaction tL_messages_sendPaidReaction = new TLRPC.TL_messages_sendPaidReaction();
                    tL_messages_sendPaidReaction.peer = s1.j1(this.a.a);
                    tL_messages_sendPaidReaction.msg_id = this.a.b;
                    tL_messages_sendPaidReaction.random_id = (Utilities.b.nextLong() & 4294967295L) | (connectionsManager.getCurrentTime() << 32);
                    tL_messages_sendPaidReaction.count = (int) this.h;
                    tL_messages_sendPaidReaction.flags |= 1;
                    long c = c();
                    if (c != 0 && c != bgc.h(this.q.a).e()) {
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
                    connectionsManager.sendRequest(tL_messages_sendPaidReaction, new zb7(this, s1, j));
                }
            }
        } else {
            this.j = true;
            this.b.f((int) (-this.h), c(), this.g);
            i2b i2bVar2 = this.q;
            i2bVar2.g -= this.h;
            nr7.f(i2bVar2.a).k(i, new Object[0]);
        }
        this.d.b();
        k0b k0bVar = this.o;
        if (k0bVar != null && (a87Var = this.b) != null && a87Var.e1() == k0bVar.c) {
            this.o.c();
        }
        i2b i2bVar3 = this.q;
        if (i2bVar3.B == this) {
            i2bVar3.B = null;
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
            return ve6.M0(2131744678, null);
        }
        if (c() != 0 && c() != bgc.h(this.q.a).e()) {
            return ve6.a0(null, null, 2131744673, bh3.s(c()));
        }
        return ve6.M0(2131744674, null);
    }
}
