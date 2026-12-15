package defpackage;

import org.telegram.tgnet.TLRPC;
public final class p98 implements chc {
    public final byte a;
    public final int b;
    public final rmc c;
    public final wv0 d;
    public final u98 e;
    public final lmc f;
    public final boolean h;
    public final boolean n;
    public final a64 r;

    public p98(int i, rmc rmcVar, wv0 wv0Var, u98 u98Var, lmc lmcVar, boolean z, boolean z2, a64 a64Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = rmcVar;
        this.d = wv0Var;
        this.e = u98Var;
        this.f = lmcVar;
        this.h = z;
        this.n = z2;
        this.r = a64Var;
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                v98.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
            default:
                v98.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
        }
    }
}
