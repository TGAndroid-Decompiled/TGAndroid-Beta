package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class m56 implements ii6 {
    public final n56 a;

    public m56(n56 n56Var) {
        this.a = n56Var;
    }

    @Override
    public final void a() {
        s56 s56Var = this.a.c;
        e eVar = s56Var.N1;
        if (eVar instanceof jx6) {
            jx6 jx6Var = (jx6) eVar;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = s56Var.k1;
            wi6 wi6Var = new wi6(1, jx6Var.n);
            wi6Var.W = jx6Var.w0;
            wi6Var.l0(tL_chatInviteExported);
            jx6Var.presentFragment(wi6Var);
        } else {
            wi6 wi6Var2 = new wi6(1, s56Var.Z1);
            wi6Var2.l0(s56Var.k1);
            wi6Var2.W = new l56(this);
            s56Var.N1.presentFragment(wi6Var2);
        }
        s56Var.dismiss();
    }

    @Override
    public final void d() {
        s56 s56Var = this.a.c;
        e eVar = s56Var.N1;
        if (eVar instanceof jx6) {
            ((jx6) eVar).r0(s56Var.k1);
        } else {
            ?? tLMethod = new TLMethod();
            tLMethod.link = s56Var.k1.link;
            tLMethod.revoked = true;
            tLMethod.peer = kq7.w1(s56Var.a).n1(-s56Var.Z1);
            ConnectionsManager.getInstance(s56Var.a).sendRequest(tLMethod, new k56(this, (byte) 0));
        }
        s56Var.dismiss();
    }

    @Override
    public final void f() {
        s56 s56Var = this.a.c;
        e eVar = s56Var.N1;
        if (eVar instanceof jx6) {
            ((jx6) eVar).m0(s56Var.k1);
        } else {
            ?? tLMethod = new TLMethod();
            tLMethod.link = s56Var.k1.link;
            tLMethod.peer = kq7.w1(s56Var.a).n1(-s56Var.Z1);
            ConnectionsManager.getInstance(s56Var.a).sendRequest(tLMethod, new k56(this, (byte) 1));
        }
        s56Var.dismiss();
    }

    @Override
    public final void e() {
    }
}
