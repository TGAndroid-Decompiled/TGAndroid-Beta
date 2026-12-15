package defpackage;

import org.telegram.tgnet.TLRPC;
public final class t98 implements lhc {
    public final byte a;
    public final int b;
    public final anc c;
    public final wv0 d;
    public final y98 e;
    public final umc f;
    public final boolean h;
    public final boolean n;
    public final d64 r;

    public t98(int i, anc ancVar, wv0 wv0Var, y98 y98Var, umc umcVar, boolean z, boolean z2, d64 d64Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = ancVar;
        this.d = wv0Var;
        this.e = y98Var;
        this.f = umcVar;
        this.h = z;
        this.n = z2;
        this.r = d64Var;
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                z98.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
            default:
                z98.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
        }
    }
}
