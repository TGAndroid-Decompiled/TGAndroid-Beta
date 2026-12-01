package defpackage;

import org.telegram.tgnet.TLRPC;
public final class k58 implements ecc {
    public final byte a;
    public final int b;
    public final thc c;
    public final zu0 d;
    public final p58 e;
    public final nhc f;
    public final boolean h;
    public final boolean n;
    public final l44 r;

    public k58(int i, thc thcVar, zu0 zu0Var, p58 p58Var, nhc nhcVar, boolean z, boolean z2, l44 l44Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = thcVar;
        this.d = zu0Var;
        this.e = p58Var;
        this.f = nhcVar;
        this.h = z;
        this.n = z2;
        this.r = l44Var;
    }

    @Override
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                q58.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
            default:
                q58.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
        }
    }
}
