package defpackage;

import org.telegram.tgnet.TLRPC;
public final class n88 implements jfc {
    public final byte a;
    public final int b;
    public final ykc c;
    public final wv0 d;
    public final s88 e;
    public final skc f;
    public final boolean h;
    public final boolean n;
    public final m54 r;

    public n88(int i, ykc ykcVar, wv0 wv0Var, s88 s88Var, skc skcVar, boolean z, boolean z2, m54 m54Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = ykcVar;
        this.d = wv0Var;
        this.e = s88Var;
        this.f = skcVar;
        this.h = z;
        this.n = z2;
        this.r = m54Var;
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                t88.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
            default:
                t88.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                return;
        }
    }
}
