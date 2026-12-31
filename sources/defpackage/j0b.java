package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;
public final class j0b {
    public final e0b a;
    public final z77 b;
    public final wu1 c;
    public final c41 d;
    public final w31 e;
    public final k0b f;
    public final boolean g;
    public long h;
    public long k;
    public boolean l;
    public boolean m;
    public nya o;
    public final h0b p;
    public final l0b q;
    public boolean i = false;
    public boolean j = false;
    public Long n = null;

    public j0b(l0b l0bVar, e0b e0bVar, z77 z77Var, wu1 wu1Var, boolean z) {
        this.q = l0bVar;
        boolean z2 = false;
        h0b h0bVar = new h0b(this, (byte) 0);
        this.p = h0bVar;
        this.a = e0bVar;
        this.b = z77Var;
        this.c = wu1Var;
        Context q = l0b.q(wu1Var);
        w31 w31Var = new w31(q, wu1Var.Na);
        this.e = w31Var;
        w31Var.a.f(2131624238, 32, 32, null);
        w31Var.b.setText(d());
        a41 a41Var = new a41(wu1Var.Na, q, true, false);
        a41Var.e(rf6.M0(2131744441, null));
        a41Var.b = new h0b(this, (byte) 1);
        ?? v31Var = new v31(q, wu1Var.Na);
        this.f = v31Var;
        v31Var.b = 5000L;
        int i = ave.pj;
        uu1 uu1Var = wu1Var.Na;
        qba qbaVar = new qba((byte) 19);
        qba qbaVar2 = new qba((byte) 20);
        int P = bwe.P(i, -1, 0, 0.0f, uu1Var);
        qbaVar2.b(P, v31Var);
        vve w = bwe.w(101, v31Var);
        w.c(i, -1, 0, 0.0f, uu1Var);
        w.n = qbaVar;
        w.o = qbaVar2;
        w.m = false;
        w.g = P;
        a41Var.addView((View) v31Var, g2i.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        a41Var.e.setPadding(pm.M(12.0f), pm.M(8.0f), pm.M(30.0f), pm.M(8.0f));
        w31Var.setButton(a41Var);
        c41 b = j41.b0(wu1Var).b(w31Var, -1);
        this.d = b;
        b.s = false;
        if (z) {
            b.k(true);
            this.m = true;
        }
        b.w = h0bVar;
        this.h = 0L;
        System.currentTimeMillis();
        if (z77Var.k.reactions != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= z77Var.k.reactions.results.size()) {
                    break;
                } else if (z77Var.k.reactions.results.get(i2).reaction instanceof xqc) {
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
        l0b l0bVar = this.q;
        int i = l0bVar.a;
        pm.r(this.p);
        this.j = true;
        this.d.b();
        nya nyaVar = this.o;
        if (nyaVar != null) {
            nyaVar.c();
        }
        boolean z = this.g;
        long c = c();
        z77 z77Var = this.b;
        z77Var.f((int) (-this.h), c, z);
        l0bVar.g -= this.h;
        ws7.f(i).k(ws7.E3, new Object[0]);
        ws7.f(i).k(ws7.q1, Long.valueOf(z77.E0(z77Var.k)), Integer.valueOf(z77Var.j1()), z77Var.k.reactions);
        if (l0bVar.B == this) {
            l0bVar.B = null;
        }
    }

    public final void b() {
        z77 z77Var;
        String str;
        int i = ws7.E3;
        pm.r(this.p);
        if (this.l) {
            if (!this.i && !this.j) {
                l0b v = l0b.v(this.q.a, false);
                gg7 w1 = gg7.w1(this.q.a);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.q.a);
                long j = this.h;
                if (v.e && v.n(null, false, false).amount < j) {
                    this.j = true;
                    this.b.f((int) (-this.h), c(), this.g);
                    l0b l0bVar = this.q;
                    l0bVar.g = 0L;
                    ws7.f(l0bVar.a).k(i, new Object[0]);
                    ws7.f(this.q.a).k(ws7.q1, Long.valueOf(z77.E0(this.b.k)), Integer.valueOf(this.b.j1()), this.b.k.reactions);
                    int i2 = (this.a.a > 0L ? 1 : (this.a.a == 0L ? 0 : -1));
                    wu1 wu1Var = this.c;
                    if (i2 >= 0) {
                        str = iif.l(wu1Var.getMessagesController().b2(Long.valueOf(this.a.a)));
                    } else {
                        iqb O0 = wu1Var.getMessagesController().O0(Long.valueOf(-this.a.a));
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
                    new c2b(parentActivity, this.c.getResourceProvider(), j, 5, str2, new i0b(this, j, (byte) 0), 0L).show();
                } else {
                    this.i = true;
                    ?? tLMethod = new TLMethod();
                    tLMethod.peer = w1.n1(this.a.a);
                    tLMethod.msg_id = this.a.b;
                    tLMethod.random_id = (Utilities.b.nextLong() & 4294967295L) | (connectionsManager.getCurrentTime() << 32);
                    tLMethod.count = (int) this.h;
                    long c = c();
                    if (c != 0 && c != zhf.h(this.q.a).e()) {
                        if (c == 2666000) {
                            tLMethod.isPrivate = new TLObject();
                        } else {
                            ?? tLObject = new TLObject();
                            tLMethod.isPrivate = tLObject;
                            tLObject.peer = w1.n1(c);
                        }
                    } else {
                        tLMethod.isPrivate = new TLObject();
                    }
                    this.q.L();
                    connectionsManager.sendRequest(tLMethod, new ec7(this, w1, j));
                }
            }
        } else {
            this.j = true;
            this.b.f((int) (-this.h), c(), this.g);
            l0b l0bVar2 = this.q;
            l0bVar2.g -= this.h;
            ws7.f(l0bVar2.a).k(i, new Object[0]);
        }
        this.d.b();
        nya nyaVar = this.o;
        if (nyaVar != null && (z77Var = this.b) != null && z77Var.j1() == nyaVar.c) {
            this.o.c();
        }
        l0b l0bVar3 = this.q;
        if (l0bVar3.B == this) {
            l0bVar3.B = null;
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
            return rf6.M0(2131744447, null);
        }
        if (c() != 0 && c() != zhf.h(this.q.a).e()) {
            return rf6.a0(null, null, 2131744442, nth.s(c()));
        }
        return rf6.M0(2131744443, null);
    }
}
