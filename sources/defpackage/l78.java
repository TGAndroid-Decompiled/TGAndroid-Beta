package defpackage;

import org.telegram.tgnet.TLRPC;
public final class l78 implements qec {
    public final byte a;
    public final int b;
    public final gkc c;
    public final mv0 d;
    public final q78 e;
    public final akc f;
    public final boolean h;
    public final boolean n;
    public final g54 r;

    public l78(int i, gkc gkcVar, mv0 mv0Var, q78 q78Var, akc akcVar, boolean z, boolean z2, g54 g54Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = gkcVar;
        this.d = mv0Var;
        this.e = q78Var;
        this.f = akcVar;
        this.h = z;
        this.n = z2;
        this.r = g54Var;
    }

    @Override
    public final void j(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                r78.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
            default:
                r78.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
        }
    }
}
