package defpackage;

import org.telegram.tgnet.TLRPC;
public final class pe6 implements rh2 {
    public final zp3 a;
    public final int b;

    public pe6(zp3 zp3Var, int i) {
        this.a = zp3Var;
        this.b = i;
    }

    @Override
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        e38.f(this.b).k(e38.s, new Object[0]);
    }

    @Override
    public final void a(TLRPC.User user) {
    }
}
