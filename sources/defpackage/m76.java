package defpackage;

import org.telegram.tgnet.TLRPC;
public final class m76 implements mf2 {
    public final bm3 a;
    public final int b;

    public m76(bm3 bm3Var, int i) {
        this.a = bm3Var;
        this.b = i;
    }

    @Override
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        dv7.f(this.b).k(dv7.s, new Object[0]);
    }

    @Override
    public final void a(TLRPC.User user) {
    }
}
