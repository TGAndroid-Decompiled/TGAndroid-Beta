package defpackage;

import org.telegram.tgnet.TLRPC;
public final class q86 implements if2 {
    public final zm3 a;
    public final int b;

    public q86(zm3 zm3Var, int i) {
        this.a = zm3Var;
        this.b = i;
    }

    @Override
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        yv7.f(this.b).k(yv7.s, new Object[0]);
    }

    @Override
    public final void a(qzc qzcVar) {
    }
}
