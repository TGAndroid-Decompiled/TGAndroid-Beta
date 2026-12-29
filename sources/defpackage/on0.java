package defpackage;
public final class on0 implements mn0 {
    public final byte a;
    public final ule b;

    public on0(ule uleVar, byte b) {
        this.a = b;
        this.b = uleVar;
    }

    @Override
    public final int e(ule uleVar, boolean z) {
        float f;
        float f2;
        int i;
        float f3;
        int i2;
        byte b = this.a;
        ule uleVar2 = this.b;
        switch (b) {
            case 0:
                if (!awg.d(t9f.w0, uleVar2)) {
                    return so2.p(yle.u0(yle.De, uleVar), 255);
                }
                if (tuh.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                return yle.q1(f, yle.u0(yle.De, uleVar));
            case 1:
                if (!awg.d(t9f.w0, uleVar2)) {
                    if (z) {
                        i = yle.m8;
                    } else {
                        i = yle.Ne;
                    }
                    return so2.p(yle.u0(i, uleVar), 255);
                }
                if (tuh.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return yle.q1(f2, yle.u0(yle.Ne, uleVar));
            default:
                if (!awg.d(t9f.w0, uleVar2)) {
                    if (z) {
                        i2 = yle.m8;
                    } else {
                        i2 = yle.Ne;
                    }
                    return yle.E(so2.p(yle.u0(i2, uleVar), 255), uleVar);
                }
                if (tuh.e(262144)) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.76f;
                }
                return yle.E(yle.q1(f3, yle.u0(yle.Ne, uleVar)), uleVar);
        }
    }
}
