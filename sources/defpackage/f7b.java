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
public final class f7b {
    public final a7b a;
    public final dc7 b;
    public final yv1 c;
    public final o41 d;
    public final i41 e;
    public final g7b f;
    public final boolean g;
    public long h;
    public long k;
    public boolean l;
    public boolean m;
    public j5b o;
    public final d7b p;
    public final h7b q;
    public boolean i = false;
    public boolean j = false;
    public Long n = null;

    public f7b(h7b h7bVar, a7b a7bVar, dc7 dc7Var, yv1 yv1Var, boolean z) {
        this.q = h7bVar;
        boolean z2 = false;
        d7b d7bVar = new d7b(this, (byte) 0);
        this.p = d7bVar;
        this.a = a7bVar;
        this.b = dc7Var;
        this.c = yv1Var;
        Context q = h7b.q(yv1Var);
        i41 i41Var = new i41(q, yv1Var.Na);
        this.e = i41Var;
        i41Var.a.f(2131624238, 32, 32, null);
        i41Var.b.setText(d());
        m41 m41Var = new m41(yv1Var.Na, q, true, false);
        m41Var.e(fj6.M0(2131744443, null));
        m41Var.b = new d7b(this, (byte) 1);
        ?? h41Var = new h41(q, yv1Var.Na);
        this.f = h41Var;
        h41Var.b = 5000L;
        int i = yle.pj;
        wv1 wv1Var = yv1Var.Na;
        xha xhaVar = new xha((byte) 19);
        xha xhaVar2 = new xha((byte) 20);
        int P = ane.P(i, -1, 0, 0.0f, wv1Var);
        xhaVar2.a(P, h41Var);
        ume w = ane.w(101, h41Var);
        w.c(i, -1, 0, 0.0f, wv1Var);
        w.n = xhaVar;
        w.o = xhaVar2;
        w.m = false;
        w.g = P;
        m41Var.addView((View) h41Var, euh.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        m41Var.e.setPadding(nm.M(12.0f), nm.M(8.0f), nm.M(30.0f), nm.M(8.0f));
        i41Var.setButton(m41Var);
        o41 b = v41.b0(yv1Var).b(i41Var, -1);
        this.d = b;
        b.s = false;
        if (z) {
            b.k(true);
            this.m = true;
        }
        b.w = d7bVar;
        this.h = 0L;
        System.currentTimeMillis();
        if (dc7Var.k.reactions != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= dc7Var.k.reactions.results.size()) {
                    break;
                } else if (dc7Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid) {
                    z2 = dc7Var.k.reactions.results.get(i2).chosen;
                    break;
                } else {
                    i2++;
                }
            }
        }
        this.g = z2;
    }

    public final void a() {
        h7b h7bVar = this.q;
        int i = h7bVar.a;
        nm.r(this.p);
        this.j = true;
        this.d.b();
        j5b j5bVar = this.o;
        if (j5bVar != null) {
            j5bVar.c();
        }
        boolean z = this.g;
        long c = c();
        dc7 dc7Var = this.b;
        dc7Var.f((int) (-this.h), c, z);
        h7bVar.g -= this.h;
        ex7.f(i).k(ex7.E3, new Object[0]);
        ex7.f(i).k(ex7.q1, Long.valueOf(dc7.E0(dc7Var.k)), Integer.valueOf(dc7Var.j1()), dc7Var.k.reactions);
        if (h7bVar.B == this) {
            h7bVar.B = null;
        }
    }

    public final void b() {
        dc7 dc7Var;
        String str;
        int i = ex7.E3;
        nm.r(this.p);
        if (this.l) {
            if (!this.i && !this.j) {
                h7b v = h7b.v(this.q.a, false);
                mk7 w1 = mk7.w1(this.q.a);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.q.a);
                long j = this.h;
                if (v.e && v.n(null, false, false).amount < j) {
                    this.j = true;
                    this.b.f((int) (-this.h), c(), this.g);
                    h7b h7bVar = this.q;
                    h7bVar.g = 0L;
                    ex7.f(h7bVar.a).k(i, new Object[0]);
                    ex7.f(this.q.a).k(ex7.q1, Long.valueOf(dc7.E0(this.b.k)), Integer.valueOf(this.b.j1()), this.b.k.reactions);
                    int i2 = (this.a.a > 0L ? 1 : (this.a.a == 0L ? 0 : -1));
                    yv1 yv1Var = this.c;
                    if (i2 >= 0) {
                        str = faf.l(yv1Var.getMessagesController().b2(Long.valueOf(this.a.a)));
                    } else {
                        bxb O0 = yv1Var.getMessagesController().O0(Long.valueOf(-this.a.a));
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
                    new a9b(parentActivity, this.c.getResourceProvider(), j, 5, str2, new e7b(this, j, (byte) 0), 0L).show();
                } else {
                    this.i = true;
                    ?? tLMethod = new TLMethod();
                    tLMethod.peer = w1.n1(this.a.a);
                    tLMethod.msg_id = this.a.b;
                    tLMethod.random_id = (Utilities.b.nextLong() & 4294967295L) | (connectionsManager.getCurrentTime() << 32);
                    tLMethod.count = (int) this.h;
                    long c = c();
                    if (c != 0 && c != t9f.h(this.q.a).e()) {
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
                    connectionsManager.sendRequest(tLMethod, new eg7(this, w1, j));
                }
            }
        } else {
            this.j = true;
            this.b.f((int) (-this.h), c(), this.g);
            h7b h7bVar2 = this.q;
            h7bVar2.g -= this.h;
            ex7.f(h7bVar2.a).k(i, new Object[0]);
        }
        this.d.b();
        j5b j5bVar = this.o;
        if (j5bVar != null && (dc7Var = this.b) != null && dc7Var.j1() == j5bVar.c) {
            this.o.c();
        }
        h7b h7bVar3 = this.q;
        if (h7bVar3.B == this) {
            h7bVar3.B = null;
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
            return fj6.M0(2131744449, null);
        }
        if (c() != 0 && c() != t9f.h(this.q.a).e()) {
            return fj6.a0(null, null, 2131744444, gj3.s(c()));
        }
        return fj6.M0(2131744445, null);
    }
}
