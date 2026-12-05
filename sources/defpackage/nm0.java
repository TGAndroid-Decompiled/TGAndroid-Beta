package defpackage;
public final class nm0 implements lm0 {
    public final byte a;
    public final hvb b;

    public nm0(hvb hvbVar, byte b) {
        this.a = b;
        this.b = hvbVar;
    }

    @Override
    public final int k(hvb hvbVar, boolean z) {
        float f;
        float f2;
        int i;
        float f3;
        int i2;
        byte b = this.a;
        hvb hvbVar2 = this.b;
        switch (b) {
            case 0:
                if (!x1e.d(nic.t0, hvbVar2)) {
                    return mo2.o(lvb.v0(lvb.Je, hvbVar), 255);
                }
                if (rc6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                return lvb.p1(f, lvb.v0(lvb.Je, hvbVar));
            case 1:
                if (!x1e.d(nic.t0, hvbVar2)) {
                    if (z) {
                        i = lvb.s8;
                    } else {
                        i = lvb.Te;
                    }
                    return mo2.o(lvb.v0(i, hvbVar), 255);
                }
                if (rc6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return lvb.p1(f2, lvb.v0(lvb.Te, hvbVar));
            default:
                if (!x1e.d(nic.t0, hvbVar2)) {
                    if (z) {
                        i2 = lvb.s8;
                    } else {
                        i2 = lvb.Te;
                    }
                    return mo2.o(lvb.v0(i2, hvbVar), 255);
                }
                if (rc6.e(262144)) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.76f;
                }
                return lvb.p1(f3, lvb.v0(lvb.Te, hvbVar));
        }
    }
}
