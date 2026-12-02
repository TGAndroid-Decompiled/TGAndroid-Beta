package defpackage;

import org.telegram.tgnet.TLRPC;
public final class c68 implements bdc {
    public final byte a;
    public final int b;
    public final ric c;
    public final lv0 d;
    public final h68 e;
    public final lic f;
    public final boolean h;
    public final boolean n;
    public final f54 r;

    public c68(int i, ric ricVar, lv0 lv0Var, h68 h68Var, lic licVar, boolean z, boolean z2, f54 f54Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = ricVar;
        this.d = lv0Var;
        this.e = h68Var;
        this.f = licVar;
        this.h = z;
        this.n = z2;
        this.r = f54Var;
    }

    @Override
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                i68.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
            default:
                i68.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
        }
    }
}
