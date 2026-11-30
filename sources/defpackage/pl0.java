package defpackage;
public final class pl0 implements nl0 {
    public final byte a;
    public final trb b;

    public pl0(trb trbVar, byte b) {
        this.a = b;
        this.b = trbVar;
    }

    @Override
    public final int k(trb trbVar, boolean z) {
        float f;
        float f2;
        int i;
        float f3;
        int i2;
        byte b = this.a;
        trb trbVar2 = this.b;
        switch (b) {
            case 0:
                if (!cyd.d(wec.t0, trbVar2)) {
                    return fn2.o(xrb.v0(xrb.Je, trbVar), 255);
                }
                if (oa6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                return xrb.p1(f, xrb.v0(xrb.Je, trbVar));
            case 1:
                if (!cyd.d(wec.t0, trbVar2)) {
                    if (z) {
                        i = xrb.s8;
                    } else {
                        i = xrb.Te;
                    }
                    return fn2.o(xrb.v0(i, trbVar), 255);
                }
                if (oa6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return xrb.p1(f2, xrb.v0(xrb.Te, trbVar));
            default:
                if (!cyd.d(wec.t0, trbVar2)) {
                    if (z) {
                        i2 = xrb.s8;
                    } else {
                        i2 = xrb.Te;
                    }
                    return fn2.o(xrb.v0(i2, trbVar), 255);
                }
                if (oa6.e(262144)) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.76f;
                }
                return xrb.p1(f3, xrb.v0(xrb.Te, trbVar));
        }
    }
}
