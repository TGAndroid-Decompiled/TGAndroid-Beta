package defpackage;

import org.telegram.tgnet.TLRPC;
public final class s98 implements jhc {
    public final byte a;
    public final int b;
    public final ymc c;
    public final wv0 d;
    public final x98 e;
    public final smc f;
    public final boolean h;
    public final boolean n;
    public final c64 r;

    public s98(int i, ymc ymcVar, wv0 wv0Var, x98 x98Var, smc smcVar, boolean z, boolean z2, c64 c64Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = ymcVar;
        this.d = wv0Var;
        this.e = x98Var;
        this.f = smcVar;
        this.h = z;
        this.n = z2;
        this.r = c64Var;
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                y98.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
            default:
                y98.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
        }
    }
}
