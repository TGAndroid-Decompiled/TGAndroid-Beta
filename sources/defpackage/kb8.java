package defpackage;

import org.telegram.tgnet.TLRPC;
public final class kb8 implements bkc {
    public final byte a;
    public final int b;
    public final dqc c;
    public final sv0 d;
    public final pb8 e;
    public final xpc f;
    public final boolean h;
    public final boolean n;
    public final b64 r;

    public kb8(int i, dqc dqcVar, sv0 sv0Var, pb8 pb8Var, xpc xpcVar, boolean z, boolean z2, b64 b64Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = dqcVar;
        this.d = sv0Var;
        this.e = pb8Var;
        this.f = xpcVar;
        this.h = z;
        this.n = z2;
        this.r = b64Var;
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                qb8.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
            default:
                qb8.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
        }
    }
}
