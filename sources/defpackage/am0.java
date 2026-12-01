package defpackage;
public final class am0 implements yl0 {
    public final byte a;
    public final atb b;

    public am0(atb atbVar, byte b) {
        this.a = b;
        this.b = atbVar;
    }

    @Override
    public final int m(atb atbVar, boolean z) {
        float f;
        float f2;
        int i;
        float f3;
        int i2;
        byte b = this.a;
        atb atbVar2 = this.b;
        switch (b) {
            case 0:
                if (!izd.d(dgc.t0, atbVar2)) {
                    return yn2.o(etb.v0(etb.Je, atbVar), 255);
                }
                if (mb6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                return etb.p1(f, etb.v0(etb.Je, atbVar));
            case 1:
                if (!izd.d(dgc.t0, atbVar2)) {
                    if (z) {
                        i = etb.s8;
                    } else {
                        i = etb.Te;
                    }
                    return yn2.o(etb.v0(i, atbVar), 255);
                }
                if (mb6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return etb.p1(f2, etb.v0(etb.Te, atbVar));
            default:
                if (!izd.d(dgc.t0, atbVar2)) {
                    if (z) {
                        i2 = etb.s8;
                    } else {
                        i2 = etb.Te;
                    }
                    return yn2.o(etb.v0(i2, atbVar), 255);
                }
                if (mb6.e(262144)) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.76f;
                }
                return etb.p1(f3, etb.v0(etb.Te, atbVar));
        }
    }
}
