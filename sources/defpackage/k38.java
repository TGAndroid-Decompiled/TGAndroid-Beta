package defpackage;

import org.telegram.tgnet.TLRPC;
public final class k38 implements cac {
    public final byte a;
    public final int b;
    public final sfc c;
    public final nv0 d;
    public final p38 e;
    public final mfc f;
    public final boolean h;
    public final boolean n;
    public final h44 r;

    public k38(int i, sfc sfcVar, nv0 nv0Var, p38 p38Var, mfc mfcVar, boolean z, boolean z2, h44 h44Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = sfcVar;
        this.d = nv0Var;
        this.e = p38Var;
        this.f = mfcVar;
        this.h = z;
        this.n = z2;
        this.r = h44Var;
    }

    @Override
    public final void i(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                q38.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
            default:
                q38.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
        }
    }
}
