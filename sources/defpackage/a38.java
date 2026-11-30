package defpackage;

import org.telegram.tgnet.TLRPC;
public final class a38 implements s9c {
    public final byte a;
    public final int b;
    public final hfc c;
    public final nu0 d;
    public final f38 e;
    public final bfc f;
    public final boolean h;
    public final boolean n;
    public final l34 r;

    public a38(int i, hfc hfcVar, nu0 nu0Var, f38 f38Var, bfc bfcVar, boolean z, boolean z2, l34 l34Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = hfcVar;
        this.d = nu0Var;
        this.e = f38Var;
        this.f = bfcVar;
        this.h = z;
        this.n = z2;
        this.r = l34Var;
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                g38.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
            default:
                g38.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
        }
    }
}
