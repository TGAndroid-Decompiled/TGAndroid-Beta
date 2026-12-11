package defpackage;

import org.telegram.tgnet.TLRPC;
public final class i76 implements lf2 {
    public final am3 a;
    public final int b;

    public i76(am3 am3Var, int i) {
        this.a = am3Var;
        this.b = i;
    }

    @Override
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        ru7.f(this.b).k(ru7.s, new Object[0]);
    }

    @Override
    public final void a(TLRPC.User user) {
    }
}
