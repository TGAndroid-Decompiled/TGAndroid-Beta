package defpackage;

import org.telegram.tgnet.TLRPC;
public final class i56 implements zd2 {
    public final jl3 a;
    public final int b;

    public i56(jl3 jl3Var, int i) {
        this.a = jl3Var;
        this.b = i;
    }

    @Override
    public final void b(int i, jqb jqbVar, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        ws7.f(this.b).k(ws7.s, new Object[0]);
    }

    @Override
    public final void a(s8d s8dVar) {
    }
}
