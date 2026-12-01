package defpackage;
public final class am0 implements yl0 {
    public final byte a;
    public final vsb b;

    public am0(vsb vsbVar, byte b) {
        this.a = b;
        this.b = vsbVar;
    }

    @Override
    public final int l(vsb vsbVar, boolean z) {
        float f;
        float f2;
        int i;
        float f3;
        int i2;
        byte b = this.a;
        vsb vsbVar2 = this.b;
        switch (b) {
            case 0:
                if (!ezd.d(yfc.t0, vsbVar2)) {
                    return yn2.o(zsb.v0(zsb.Je, vsbVar), 255);
                }
                if (mb6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                return zsb.p1(f, zsb.v0(zsb.Je, vsbVar));
            case 1:
                if (!ezd.d(yfc.t0, vsbVar2)) {
                    if (z) {
                        i = zsb.s8;
                    } else {
                        i = zsb.Te;
                    }
                    return yn2.o(zsb.v0(i, vsbVar), 255);
                }
                if (mb6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return zsb.p1(f2, zsb.v0(zsb.Te, vsbVar));
            default:
                if (!ezd.d(yfc.t0, vsbVar2)) {
                    if (z) {
                        i2 = zsb.s8;
                    } else {
                        i2 = zsb.Te;
                    }
                    return yn2.o(zsb.v0(i2, vsbVar), 255);
                }
                if (mb6.e(262144)) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.76f;
                }
                return zsb.p1(f3, zsb.v0(zsb.Te, vsbVar));
        }
    }
}
