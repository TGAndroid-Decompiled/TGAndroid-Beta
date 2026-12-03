package defpackage;

import org.telegram.tgnet.TLRPC;
public final class o56 implements df2 {
    public final rl3 a;
    public final int b;

    public o56(rl3 rl3Var, int i) {
        this.a = rl3Var;
        this.b = i;
    }

    @Override
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        ds7.f(this.b).k(ds7.s, new Object[0]);
    }

    @Override
    public final void a(TLRPC.User user) {
    }
}
