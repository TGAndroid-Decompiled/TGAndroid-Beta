package defpackage;

import org.telegram.tgnet.TLRPC;
public final class b68 implements adc {
    public final byte a;
    public final int b;
    public final qic c;
    public final lv0 d;
    public final g68 e;
    public final kic f;
    public final boolean h;
    public final boolean n;
    public final f54 r;

    public b68(int i, qic qicVar, lv0 lv0Var, g68 g68Var, kic kicVar, boolean z, boolean z2, f54 f54Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = qicVar;
        this.d = lv0Var;
        this.e = g68Var;
        this.f = kicVar;
        this.h = z;
        this.n = z2;
        this.r = f54Var;
    }

    @Override
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                h68.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
            default:
                h68.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
        }
    }
}
