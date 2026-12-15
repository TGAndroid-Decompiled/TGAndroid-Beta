package defpackage;

import org.telegram.tgnet.TLRPC;
public final class v98 implements nhc {
    public final byte a;
    public final int b;
    public final dnc c;
    public final wv0 d;
    public final aa8 e;
    public final xmc f;
    public final boolean h;
    public final boolean n;
    public final d64 r;

    public v98(int i, dnc dncVar, wv0 wv0Var, aa8 aa8Var, xmc xmcVar, boolean z, boolean z2, d64 d64Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = dncVar;
        this.d = wv0Var;
        this.e = aa8Var;
        this.f = xmcVar;
        this.h = z;
        this.n = z2;
        this.r = d64Var;
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                ba8.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
            default:
                ba8.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
        }
    }
}
