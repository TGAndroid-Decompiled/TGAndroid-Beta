package defpackage;

import org.telegram.tgnet.TLRPC;
public final class i58 implements bcc {
    public final byte a;
    public final int b;
    public final qhc c;
    public final zu0 d;
    public final n58 e;
    public final khc f;
    public final boolean h;
    public final boolean n;
    public final k44 r;

    public i58(int i, qhc qhcVar, zu0 zu0Var, n58 n58Var, khc khcVar, boolean z, boolean z2, k44 k44Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = qhcVar;
        this.d = zu0Var;
        this.e = n58Var;
        this.f = khcVar;
        this.h = z;
        this.n = z2;
        this.r = k44Var;
    }

    @Override
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                o58.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
            default:
                o58.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
        }
    }
}
