package defpackage;
public final class ko0 implements io0 {
    public final byte a;
    public final krd b;

    public ko0(krd krdVar, byte b) {
        this.a = b;
        this.b = krdVar;
    }

    @Override
    public final int f(krd krdVar, boolean z) {
        float f;
        float f2;
        int i;
        float f3;
        int i2;
        byte b = this.a;
        krd krdVar2 = this.b;
        switch (b) {
            case 0:
                if (!r1g.d(mfe.w0, krdVar2)) {
                    return gr2.p(ord.u0(ord.De, krdVar), 255);
                }
                if (il6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                return ord.q1(f, ord.u0(ord.De, krdVar));
            case 1:
                if (!r1g.d(mfe.w0, krdVar2)) {
                    if (z) {
                        i = ord.m8;
                    } else {
                        i = ord.Ne;
                    }
                    return gr2.p(ord.u0(i, krdVar), 255);
                }
                if (il6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return ord.q1(f2, ord.u0(ord.Ne, krdVar));
            default:
                if (!r1g.d(mfe.w0, krdVar2)) {
                    if (z) {
                        i2 = ord.m8;
                    } else {
                        i2 = ord.Ne;
                    }
                    return ord.E(gr2.p(ord.u0(i2, krdVar), 255), krdVar);
                }
                if (il6.e(262144)) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.76f;
                }
                return ord.E(ord.q1(f3, ord.u0(ord.Ne, krdVar)), krdVar);
        }
    }
}
