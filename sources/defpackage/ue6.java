package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ue6 implements yh2 {
    public final eq3 a;
    public final int b;

    public ue6(eq3 eq3Var, int i) {
        this.a = eq3Var;
        this.b = i;
    }

    @Override
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        v28.f(this.b).k(v28.s, new Object[0]);
    }

    @Override
    public final void a(TLRPC.User user) {
    }
}
