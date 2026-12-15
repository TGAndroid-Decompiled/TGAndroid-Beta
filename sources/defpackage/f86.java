package defpackage;

import org.telegram.tgnet.TLRPC;
public final class f86 implements uf2 {
    public final nm3 a;
    public final int b;

    public f86(nm3 nm3Var, int i) {
        this.a = nm3Var;
        this.b = i;
    }

    @Override
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        ov7.f(this.b).k(ov7.s, new Object[0]);
    }

    @Override
    public final void a(TLRPC.User user) {
    }
}
