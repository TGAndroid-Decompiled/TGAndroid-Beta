package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class m5b {
    public final h5b a;
    public final xa7 b;
    public final yv1 c;
    public final n41 d;
    public final h41 e;
    public final n5b f;
    public final boolean g;
    public long h;
    public long k;
    public boolean l;
    public boolean m;
    public q3b o;
    public final k5b p;
    public final o5b q;
    public boolean i = false;
    public boolean j = false;
    public Long n = null;

    public m5b(o5b o5bVar, h5b h5bVar, xa7 xa7Var, yv1 yv1Var, boolean z) {
        this.q = o5bVar;
        boolean z2 = false;
        k5b k5bVar = new k5b(this, (byte) 0);
        this.p = k5bVar;
        this.a = h5bVar;
        this.b = xa7Var;
        this.c = yv1Var;
        Context q = o5b.q(yv1Var);
        h41 h41Var = new h41(q, yv1Var.Na);
        this.e = h41Var;
        h41Var.a.f(2131624238, 32, 32, null);
        h41Var.b.setText(d());
        l41 l41Var = new l41(yv1Var.Na, q, true, false);
        l41Var.e(ki6.M0(2131744476, null));
        l41Var.b = new k5b(this, (byte) 1);
        ?? g41Var = new g41(q, yv1Var.Na);
        this.f = g41Var;
        g41Var.b = 5000L;
        int i = aje.pj;
        wv1 wv1Var = yv1Var.Na;
        t6a t6aVar = new t6a((byte) 20);
        t6a t6aVar2 = new t6a((byte) 21);
        int P = cke.P(i, -1, 0, 0.0f, wv1Var);
        t6aVar2.b(P, g41Var);
        wje w = cke.w(101, g41Var);
        w.c(i, -1, 0, 0.0f, wv1Var);
        w.n = t6aVar;
        w.o = t6aVar2;
        w.m = false;
        w.g = P;
        l41Var.addView((View) g41Var, nqh.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        l41Var.e.setPadding(nm.M(12.0f), nm.M(8.0f), nm.M(30.0f), nm.M(8.0f));
        h41Var.setButton(l41Var);
        n41 b = u41.b0(yv1Var).b(h41Var, -1);
        this.d = b;
        b.s = false;
        if (z) {
            b.k(true);
            this.m = true;
        }
        b.w = k5bVar;
        this.h = 0L;
        System.currentTimeMillis();
        if (xa7Var.k.reactions != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= xa7Var.k.reactions.results.size()) {
                    break;
                } else if (xa7Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid) {
                    z2 = xa7Var.k.reactions.results.get(i2).chosen;
                    break;
                } else {
                    i2++;
                }
            }
        }
        this.g = z2;
    }

    public final void a() {
        o5b o5bVar = this.q;
        int i = o5bVar.a;
        nm.r(this.p);
        this.j = true;
        this.d.b();
        q3b q3bVar = this.o;
        if (q3bVar != null) {
            q3bVar.c();
        }
        boolean z = this.g;
        long c = c();
        xa7 xa7Var = this.b;
        xa7Var.f((int) (-this.h), c, z);
        o5bVar.g -= this.h;
        yv7.f(i).k(yv7.E3, new Object[0]);
        yv7.f(i).k(yv7.q1, Long.valueOf(xa7.E0(xa7Var.k)), Integer.valueOf(xa7Var.j1()), xa7Var.k.reactions);
        if (o5bVar.B == this) {
            o5bVar.B = null;
        }
    }

    public final void b() {
        xa7 xa7Var;
        String str;
        int i = yv7.E3;
        nm.r(this.p);
        if (this.l) {
            if (!this.i && !this.j) {
                o5b v = o5b.v(this.q.a, false);
                gj7 w1 = gj7.w1(this.q.a);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.q.a);
                long j = this.h;
                if (v.e && v.n(null, false, false).amount < j) {
                    this.j = true;
                    this.b.f((int) (-this.h), c(), this.g);
                    o5b o5bVar = this.q;
                    o5bVar.g = 0L;
                    yv7.f(o5bVar.a).k(i, new Object[0]);
                    yv7.f(this.q.a).k(yv7.q1, Long.valueOf(xa7.E0(this.b.k)), Integer.valueOf(this.b.j1()), this.b.k.reactions);
                    int i2 = (this.a.a > 0L ? 1 : (this.a.a == 0L ? 0 : -1));
                    yv1 yv1Var = this.c;
                    if (i2 >= 0) {
                        str = n6f.l(yv1Var.getMessagesController().b2(Long.valueOf(this.a.a)));
                    } else {
                        tub O0 = yv1Var.getMessagesController().O0(Long.valueOf(-this.a.a));
                        if (O0 == null) {
                            str = "";
                        } else {
                            str = O0.title;
                        }
                    }
                    String str2 = str;
                    Context parentActivity = this.c.getParentActivity();
                    if (parentActivity == null) {
                        parentActivity = LaunchActivity.N1;
                    }
                    if (parentActivity == null) {
                        parentActivity = a.b;
                    }
                    new h7b(parentActivity, this.c.getResourceProvider(), j, 5, str2, new l5b(this, j, (byte) 0), 0L).show();
                } else {
                    this.i = true;
                    ?? tLMethod = new TLMethod();
                    tLMethod.peer = w1.n1(this.a.a);
                    tLMethod.msg_id = this.a.b;
                    tLMethod.random_id = (Utilities.b.nextLong() & 4294967295L) | (connectionsManager.getCurrentTime() << 32);
                    tLMethod.count = (int) this.h;
                    long c = c();
                    if (c != 0 && c != b6f.h(this.q.a).e()) {
                        if (c == 2666000) {
                            tLMethod.isPrivate = new TL_stars.paidReactionPrivacyAnonymous();
                        } else {
                            TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                            tLMethod.isPrivate = paidreactionprivacypeer;
                            paidreactionprivacypeer.peer = w1.n1(c);
                        }
                    } else {
                        tLMethod.isPrivate = new TL_stars.paidReactionPrivacyDefault();
                    }
                    this.q.L();
                    connectionsManager.sendRequest(tLMethod, new xe7(this, w1, j));
                }
            }
        } else {
            this.j = true;
            this.b.f((int) (-this.h), c(), this.g);
            o5b o5bVar2 = this.q;
            o5bVar2.g -= this.h;
            yv7.f(o5bVar2.a).k(i, new Object[0]);
        }
        this.d.b();
        q3b q3bVar = this.o;
        if (q3bVar != null && (xa7Var = this.b) != null && xa7Var.j1() == q3bVar.c) {
            this.o.c();
        }
        o5b o5bVar3 = this.q;
        if (o5bVar3.B == this) {
            o5bVar3.B = null;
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
            return ki6.M0(2131744482, null);
        }
        if (c() != 0 && c() != b6f.h(this.q.a).e()) {
            return ki6.a0(null, null, 2131744477, fj3.s(c()));
        }
        return ki6.M0(2131744478, null);
    }
}
