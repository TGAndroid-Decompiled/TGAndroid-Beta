package defpackage;

import org.telegram.tgnet.TLRPC;
public final class v46 implements qe2 {
    public final yk3 a;
    public final int b;

    public v46(yk3 yk3Var, int i) {
        this.a = yk3Var;
        this.b = i;
    }

    @Override
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        nr7.f(this.b).k(nr7.s, new Object[0]);
    }

    @Override
    public final void a(TLRPC.User user) {
    }
}
