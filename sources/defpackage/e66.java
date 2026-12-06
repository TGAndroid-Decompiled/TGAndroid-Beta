package defpackage;

import org.telegram.tgnet.TLRPC;
public final class e66 implements if2 {
    public final xl3 a;
    public final int b;

    public e66(xl3 xl3Var, int i) {
        this.a = xl3Var;
        this.b = i;
    }

    @Override
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        yt7.f(this.b).k(yt7.s, new Object[0]);
    }

    @Override
    public final void a(TLRPC.User user) {
    }
}
