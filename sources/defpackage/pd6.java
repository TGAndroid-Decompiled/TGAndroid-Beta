package defpackage;

import org.telegram.tgnet.TLRPC;
public final class pd6 implements xg2 {
    public final bp3 a;
    public final int b;

    public pd6(bp3 bp3Var, int i) {
        this.a = bp3Var;
        this.b = i;
    }

    @Override
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        v18.f(this.b).k(v18.s, new Object[0]);
    }

    @Override
    public final void a(TLRPC.User user) {
    }
}
