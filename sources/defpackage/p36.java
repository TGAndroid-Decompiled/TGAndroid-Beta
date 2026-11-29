package defpackage;

import org.telegram.tgnet.TLRPC;
public final class p36 implements te2 {
    public final bl3 a;
    public final int b;

    public p36(bl3 bl3Var, int i) {
        this.a = bl3Var;
        this.b = i;
    }

    @Override
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        op7.f(this.b).k(op7.s, new Object[0]);
    }

    @Override
    public final void a(TLRPC.User user) {
    }
}
