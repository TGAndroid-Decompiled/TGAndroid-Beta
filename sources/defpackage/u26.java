package defpackage;

import org.telegram.tgnet.TLRPC;
public final class u26 implements vd2 {
    public final dk3 a;
    public final int b;

    public u26(dk3 dk3Var, int i) {
        this.a = dk3Var;
        this.b = i;
    }

    @Override
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        ep7.f(this.b).k(ep7.s, new Object[0]);
    }

    @Override
    public final void a(TLRPC.User user) {
    }
}
