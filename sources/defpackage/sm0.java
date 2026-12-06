package defpackage;
public final class sm0 implements qm0 {
    public final byte a;
    public final nvb b;

    public sm0(nvb nvbVar, byte b) {
        this.a = b;
        this.b = nvbVar;
    }

    @Override
    public final int l(nvb nvbVar, boolean z) {
        float f;
        float f2;
        int i;
        float f3;
        int i2;
        byte b = this.a;
        nvb nvbVar2 = this.b;
        switch (b) {
            case 0:
                if (!c2e.d(uic.t0, nvbVar2)) {
                    return qo2.o(svb.w0(svb.Je, nvbVar), 255);
                }
                if (wc6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                return svb.r1(f, svb.w0(svb.Je, nvbVar));
            case 1:
                if (!c2e.d(uic.t0, nvbVar2)) {
                    if (z) {
                        i = svb.s8;
                    } else {
                        i = svb.Te;
                    }
                    return qo2.o(svb.w0(i, nvbVar), 255);
                }
                if (wc6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return svb.r1(f2, svb.w0(svb.Te, nvbVar));
            default:
                if (!c2e.d(uic.t0, nvbVar2)) {
                    if (z) {
                        i2 = svb.s8;
                    } else {
                        i2 = svb.Te;
                    }
                    return qo2.o(svb.w0(i2, nvbVar), 255);
                }
                if (wc6.e(262144)) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.76f;
                }
                return svb.r1(f3, svb.w0(svb.Te, nvbVar));
        }
    }
}
