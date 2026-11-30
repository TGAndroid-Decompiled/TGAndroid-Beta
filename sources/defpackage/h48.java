package defpackage;

import org.telegram.tgnet.TLRPC;
public final class h48 implements zac {
    public final byte a;
    public final int b;
    public final ogc c;
    public final nu0 d;
    public final m48 e;
    public final igc f;
    public final boolean h;
    public final boolean n;
    public final o34 r;

    public h48(int i, ogc ogcVar, nu0 nu0Var, m48 m48Var, igc igcVar, boolean z, boolean z2, o34 o34Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = ogcVar;
        this.d = nu0Var;
        this.e = m48Var;
        this.f = igcVar;
        this.h = z;
        this.n = z2;
        this.r = o34Var;
    }

    @Override
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                n48.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
            default:
                n48.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
        }
    }
}
