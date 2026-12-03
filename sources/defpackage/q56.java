package defpackage;

import org.telegram.tgnet.TLRPC;
public final class q56 implements ef2 {
    public final sl3 a;
    public final int b;

    public q56(sl3 sl3Var, int i) {
        this.a = sl3Var;
        this.b = i;
    }

    @Override
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        es7.f(this.b).k(es7.s, new Object[0]);
    }

    @Override
    public final void a(TLRPC.User user) {
    }
}
