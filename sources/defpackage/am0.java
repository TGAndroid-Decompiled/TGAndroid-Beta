package defpackage;
public final class am0 implements yl0 {
    public final byte a;
    public final ysb b;

    public am0(ysb ysbVar, byte b) {
        this.a = b;
        this.b = ysbVar;
    }

    @Override
    public final int l(ysb ysbVar, boolean z) {
        float f;
        float f2;
        int i;
        float f3;
        int i2;
        byte b = this.a;
        ysb ysbVar2 = this.b;
        switch (b) {
            case 0:
                if (!hzd.d(bgc.t0, ysbVar2)) {
                    return yn2.o(ctb.v0(ctb.Je, ysbVar), 255);
                }
                if (mb6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                return ctb.p1(f, ctb.v0(ctb.Je, ysbVar));
            case 1:
                if (!hzd.d(bgc.t0, ysbVar2)) {
                    if (z) {
                        i = ctb.s8;
                    } else {
                        i = ctb.Te;
                    }
                    return yn2.o(ctb.v0(i, ysbVar), 255);
                }
                if (mb6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return ctb.p1(f2, ctb.v0(ctb.Te, ysbVar));
            default:
                if (!hzd.d(bgc.t0, ysbVar2)) {
                    if (z) {
                        i2 = ctb.s8;
                    } else {
                        i2 = ctb.Te;
                    }
                    return yn2.o(ctb.v0(i2, ysbVar), 255);
                }
                if (mb6.e(262144)) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.76f;
                }
                return ctb.p1(f3, ctb.v0(ctb.Te, ysbVar));
        }
    }
}
