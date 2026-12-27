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
public final class qgb {
    public final lgb a;
    public final vh7 b;
    public final rx1 c;
    public final q51 d;
    public final k51 e;
    public final rgb f;
    public final boolean g;
    public long h;
    public long k;
    public boolean l;
    public boolean m;
    public ueb o;
    public final ogb p;
    public final sgb q;
    public boolean i = false;
    public boolean j = false;
    public Long n = null;

    public qgb(sgb sgbVar, lgb lgbVar, vh7 vh7Var, rx1 rx1Var, boolean z) {
        this.q = sgbVar;
        boolean z2 = false;
        ogb ogbVar = new ogb(this, (byte) 0);
        this.p = ogbVar;
        this.a = lgbVar;
        this.b = vh7Var;
        this.c = rx1Var;
        Context q = sgb.q(rx1Var);
        k51 k51Var = new k51(q, rx1Var.Na);
        this.e = k51Var;
        k51Var.a.f(2131624238, 32, 32, null);
        k51Var.b.setText(d());
        o51 o51Var = new o51(rx1Var.Na, q, true, false);
        o51Var.e(qo6.M0(2131744476, null));
        o51Var.b = new ogb(this, (byte) 1);
        ?? j51Var = new j51(q, rx1Var.Na);
        this.f = j51Var;
        j51Var.b = 5000L;
        int i = ord.pj;
        px1 px1Var = rx1Var.Na;
        oga ogaVar = new oga((byte) 20);
        oga ogaVar2 = new oga((byte) 21);
        int P = qsd.P(i, -1, 0, 0.0f, px1Var);
        ogaVar2.d(P, j51Var);
        ksd w = qsd.w(101, j51Var);
        w.c(i, -1, 0, 0.0f, px1Var);
        w.n = ogaVar;
        w.o = ogaVar2;
        w.m = false;
        w.g = P;
        o51Var.addView((View) j51Var, tzg.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        o51Var.e.setPadding(an.M(12.0f), an.M(8.0f), an.M(30.0f), an.M(8.0f));
        k51Var.setButton(o51Var);
        q51 b = x51.b0(rx1Var).b(k51Var, -1);
        this.d = b;
        b.s = false;
        if (z) {
            b.k(true);
            this.m = true;
        }
        b.w = ogbVar;
        this.h = 0L;
        System.currentTimeMillis();
        if (vh7Var.k.reactions != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= vh7Var.k.reactions.results.size()) {
                    break;
                } else if (vh7Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid) {
                    z2 = vh7Var.k.reactions.results.get(i2).chosen;
                    break;
                } else {
                    i2++;
                }
            }
        }
        this.g = z2;
    }

    public final void a() {
        sgb sgbVar = this.q;
        int i = sgbVar.a;
        an.r(this.p);
        this.j = true;
        this.d.b();
        ueb uebVar = this.o;
        if (uebVar != null) {
            uebVar.c();
        }
        boolean z = this.g;
        long c = c();
        vh7 vh7Var = this.b;
        vh7Var.f((int) (-this.h), c, z);
        sgbVar.g -= this.h;
        e38.f(i).k(e38.E3, new Object[0]);
        e38.f(i).k(e38.q1, Long.valueOf(vh7.E0(vh7Var.k)), Integer.valueOf(vh7Var.i1()), vh7Var.k.reactions);
        if (sgbVar.B == this) {
            sgbVar.B = null;
        }
    }

    public final void b() {
        vh7 vh7Var;
        String str;
        int i = e38.E3;
        an.r(this.p);
        if (this.l) {
            if (!this.i && !this.j) {
                sgb v = sgb.v(this.q.a, false);
                kq7 w1 = kq7.w1(this.q.a);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.q.a);
                long j = this.h;
                if (v.e && v.n(null, false, false).amount < j) {
                    this.j = true;
                    this.b.f((int) (-this.h), c(), this.g);
                    sgb sgbVar = this.q;
                    sgbVar.g = 0L;
                    e38.f(sgbVar.a).k(i, new Object[0]);
                    e38.f(this.q.a).k(e38.q1, Long.valueOf(vh7.E0(this.b.k)), Integer.valueOf(this.b.i1()), this.b.k.reactions);
                    int i2 = (this.a.a > 0L ? 1 : (this.a.a == 0L ? 0 : -1));
                    rx1 rx1Var = this.c;
                    if (i2 >= 0) {
                        str = zfe.l(rx1Var.getMessagesController().b2(Long.valueOf(this.a.a)));
                    } else {
                        TLRPC.Chat O0 = rx1Var.getMessagesController().O0(Long.valueOf(-this.a.a));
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
                    new lib(parentActivity, this.c.getResourceProvider(), j, 5, str2, new pgb(this, j, (byte) 0), 0L).show();
                } else {
                    this.i = true;
                    ?? tLMethod = new TLMethod();
                    tLMethod.peer = w1.n1(this.a.a);
                    tLMethod.msg_id = this.a.b;
                    tLMethod.random_id = (Utilities.b.nextLong() & 4294967295L) | (connectionsManager.getCurrentTime() << 32);
                    tLMethod.count = (int) this.h;
                    long c = c();
                    if (c != 0 && c != mfe.h(this.q.a).e()) {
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
                    connectionsManager.sendRequest(tLMethod, new zl7(this, w1, j));
                }
            }
        } else {
            this.j = true;
            this.b.f((int) (-this.h), c(), this.g);
            sgb sgbVar2 = this.q;
            sgbVar2.g -= this.h;
            e38.f(sgbVar2.a).k(i, new Object[0]);
        }
        this.d.b();
        ueb uebVar = this.o;
        if (uebVar != null && (vh7Var = this.b) != null && vh7Var.i1() == uebVar.c) {
            this.o.c();
        }
        sgb sgbVar3 = this.q;
        if (sgbVar3.B == this) {
            sgbVar3.B = null;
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
            return qo6.M0(2131744482, null);
        }
        if (c() != 0 && c() != mfe.h(this.q.a).e()) {
            return qo6.a0(null, null, 2131744477, dm3.s(c()));
        }
        return qo6.M0(2131744478, null);
    }
}
