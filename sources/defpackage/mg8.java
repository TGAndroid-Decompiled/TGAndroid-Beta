package defpackage;

import org.telegram.tgnet.TLRPC;
public final class mg8 implements cqc {
    public final byte a;
    public final int b;
    public final zvc c;
    public final kw0 d;
    public final rg8 e;
    public final tvc f;
    public final boolean h;
    public final boolean n;
    public final w84 r;

    public mg8(int i, zvc zvcVar, kw0 kw0Var, rg8 rg8Var, tvc tvcVar, boolean z, boolean z2, w84 w84Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = zvcVar;
        this.d = kw0Var;
        this.e = rg8Var;
        this.f = tvcVar;
        this.h = z;
        this.n = z2;
        this.r = w84Var;
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                sg8.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
            default:
                sg8.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
        }
    }
}
