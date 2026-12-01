package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class h2b {
    public final c2b a;
    public final z77 b;
    public final ov1 c;
    public final h31 d;
    public final b31 e;
    public final i2b f;
    public final boolean g;
    public long h;
    public long k;
    public boolean l;
    public boolean m;
    public l0b o;
    public final f2b p;
    public final j2b q;
    public boolean i = false;
    public boolean j = false;
    public Long n = null;

    public h2b(j2b j2bVar, c2b c2bVar, z77 z77Var, ov1 ov1Var, boolean z) {
        this.q = j2bVar;
        boolean z2 = false;
        f2b f2bVar = new f2b(this, (byte) 0);
        this.p = f2bVar;
        this.a = c2bVar;
        this.b = z77Var;
        this.c = ov1Var;
        Context q = j2b.q(ov1Var);
        b31 b31Var = new b31(q, ov1Var.Da);
        this.e = b31Var;
        b31Var.a.f(2131624223, 32, 32, null);
        b31Var.b.setText(d());
        f31 f31Var = new f31(ov1Var.Da, q, true, false);
        f31Var.e(ue6.M0(2131744670, null));
        f31Var.b = new f2b(this, (byte) 1);
        ?? a31Var = new a31(q, ov1Var.Da);
        this.f = a31Var;
        a31Var.b = 5000L;
        int i = etb.xj;
        mv1 mv1Var = ov1Var.Da;
        wka wkaVar = new wka((byte) 9);
        wka wkaVar2 = new wka((byte) 10);
        int P = cub.P(i, -1, 0, 0.0f, mv1Var);
        wkaVar2.a(P, a31Var);
        wtb w = cub.w(101, a31Var);
        w.c(i, -1, 0, 0.0f, mv1Var);
        w.n = wkaVar;
        w.o = wkaVar2;
        w.m = false;
        w.g = P;
        f31Var.addView((View) a31Var, vxe.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        f31Var.e.setPadding(gl.M(12.0f), gl.M(8.0f), gl.M(30.0f), gl.M(8.0f));
        b31Var.setButton(f31Var);
        h31 b = p31.b0(ov1Var).b(b31Var, -1);
        this.d = b;
        b.s = false;
        if (z) {
            b.k(true);
            this.m = true;
        }
        b.w = f2bVar;
        this.h = 0L;
        System.currentTimeMillis();
        if (z77Var.k.reactions != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= z77Var.k.reactions.results.size()) {
                    break;
                } else if (z77Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid) {
                    z2 = z77Var.k.reactions.results.get(i2).chosen;
                    break;
                } else {
                    i2++;
                }
            }
        }
        this.g = z2;
    }

    public final void a() {
        j2b j2bVar = this.q;
        int i = j2bVar.a;
        gl.r(this.p);
        this.j = true;
        this.d.b();
        l0b l0bVar = this.o;
        if (l0bVar != null) {
            l0bVar.c();
        }
        boolean z = this.g;
        long c = c();
        z77 z77Var = this.b;
        z77Var.f((int) (-this.h), c, z);
        j2bVar.g -= this.h;
        or7.f(i).k(or7.z3, new Object[0]);
        or7.f(i).k(or7.o1, Long.valueOf(z77.B0(z77Var.k)), Integer.valueOf(z77Var.e1()), z77Var.k.reactions);
        if (j2bVar.B == this) {
            j2bVar.B = null;
        }
    }

    public final void b() {
        z77 z77Var;
        String str;
        int i = or7.z3;
        gl.r(this.p);
        if (this.l) {
            if (!this.i && !this.j) {
                j2b v = j2b.v(this.q.a, false);
                fg7 s1 = fg7.s1(this.q.a);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.q.a);
                long j = this.h;
                if (v.e && v.n(null, false, false).amount < j) {
                    this.j = true;
                    this.b.f((int) (-this.h), c(), this.g);
                    j2b j2bVar = this.q;
                    j2bVar.g = 0L;
                    or7.f(j2bVar.a).k(i, new Object[0]);
                    or7.f(this.q.a).k(or7.o1, Long.valueOf(z77.B0(this.b.k)), Integer.valueOf(this.b.e1()), this.b.k.reactions);
                    int i2 = (this.a.a > 0L ? 1 : (this.a.a == 0L ? 0 : -1));
                    ov1 ov1Var = this.c;
                    if (i2 >= 0) {
                        str = rgc.l(ov1Var.getMessagesController().X1(Long.valueOf(this.a.a)));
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
                    new c4b(parentActivity, this.c.getResourceProvider(), j, 5, str2, new g2b(this, j, (byte) 0), 0L).show();
                } else {
                    this.i = true;
                    TLRPC.TL_messages_sendPaidReaction tL_messages_sendPaidReaction = new TLRPC.TL_messages_sendPaidReaction();
                    tL_messages_sendPaidReaction.peer = s1.j1(this.a.a);
                    tL_messages_sendPaidReaction.msg_id = this.a.b;
                    tL_messages_sendPaidReaction.random_id = (Utilities.b.nextLong() & 4294967295L) | (connectionsManager.getCurrentTime() << 32);
                    tL_messages_sendPaidReaction.count = (int) this.h;
                    tL_messages_sendPaidReaction.flags |= 1;
                    long c = c();
                    if (c != 0 && c != dgc.h(this.q.a).e()) {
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
            j2b j2bVar2 = this.q;
            j2bVar2.g -= this.h;
            or7.f(j2bVar2.a).k(i, new Object[0]);
        }
        this.d.b();
        l0b l0bVar = this.o;
        if (l0bVar != null && (z77Var = this.b) != null && z77Var.e1() == l0bVar.c) {
            this.o.c();
        }
        j2b j2bVar3 = this.q;
        if (j2bVar3.B == this) {
            j2bVar3.B = null;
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
            return ue6.M0(2131744676, null);
        }
        if (c() != 0 && c() != dgc.h(this.q.a).e()) {
            return ue6.a0(null, null, 2131744671, bh3.s(c()));
        }
        return ue6.M0(2131744672, null);
    }
}
