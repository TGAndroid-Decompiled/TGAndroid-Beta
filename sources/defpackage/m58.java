package defpackage;

import org.telegram.tgnet.TLRPC;
public final class m58 implements gcc {
    public final byte a;
    public final int b;
    public final whc c;
    public final zu0 d;
    public final r58 e;
    public final qhc f;
    public final boolean h;
    public final boolean n;
    public final k44 r;

    public m58(int i, whc whcVar, zu0 zu0Var, r58 r58Var, qhc qhcVar, boolean z, boolean z2, k44 k44Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = whcVar;
        this.d = zu0Var;
        this.e = r58Var;
        this.f = qhcVar;
        this.h = z;
        this.n = z2;
        this.r = k44Var;
    }

    @Override
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                s58.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
            default:
                s58.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
        }
    }
}
