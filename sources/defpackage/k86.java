package defpackage;

import org.telegram.tgnet.TLRPC;
public final class k86 implements uf2 {
    public final om3 a;
    public final int b;

    public k86(om3 om3Var, int i) {
        this.a = om3Var;
        this.b = i;
    }

    @Override
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        uv7.f(this.b).k(uv7.s, new Object[0]);
    }

    @Override
    public final void a(TLRPC.User user) {
    }
}
