package defpackage;

import org.telegram.tgnet.TLRPC;
public final class s78 implements xec {
    public final byte a;
    public final int b;
    public final nkc c;
    public final rv0 d;
    public final x78 e;
    public final hkc f;
    public final boolean h;
    public final boolean n;
    public final k54 r;

    public s78(int i, nkc nkcVar, rv0 rv0Var, x78 x78Var, hkc hkcVar, boolean z, boolean z2, k54 k54Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = nkcVar;
        this.d = rv0Var;
        this.e = x78Var;
        this.f = hkcVar;
        this.h = z;
        this.n = z2;
        this.r = k54Var;
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                y78.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
            default:
                y78.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
        }
    }
}
