package defpackage;

import org.telegram.tgnet.TLRPC;
public final class t86 implements jf2 {
    public final an3 a;
    public final int b;

    public t86(an3 an3Var, int i) {
        this.a = an3Var;
        this.b = i;
    }

    @Override
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        ex7.f(this.b).k(ex7.s, new Object[0]);
    }

    @Override
    public final void a(k2d k2dVar) {
    }
}
