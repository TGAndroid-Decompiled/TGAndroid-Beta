package defpackage;
public final class in0 implements gn0 {
    public final byte a;
    public final wue b;

    public in0(wue wueVar, byte b) {
        this.a = b;
        this.b = wueVar;
    }

    @Override
    public final int e(wue wueVar, boolean z) {
        float f;
        float f2;
        int i;
        float f3;
        int i2;
        byte b = this.a;
        wue wueVar2 = this.b;
        switch (b) {
            case 0:
                if (!u3h.d(zhf.w0, wueVar2)) {
                    return en2.p(ave.u0(ave.De, wueVar), 255);
                }
                if (a3i.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                return ave.q1(f, ave.u0(ave.De, wueVar));
            case 1:
                if (!u3h.d(zhf.w0, wueVar2)) {
                    if (z) {
                        i = ave.m8;
                    } else {
                        i = ave.Ne;
                    }
                    return en2.p(ave.u0(i, wueVar), 255);
                }
                if (a3i.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return ave.q1(f2, ave.u0(ave.Ne, wueVar));
            default:
                if (!u3h.d(zhf.w0, wueVar2)) {
                    if (z) {
                        i2 = ave.m8;
                    } else {
                        i2 = ave.Ne;
                    }
                    return ave.E(en2.p(ave.u0(i2, wueVar), 255), wueVar);
                }
                if (a3i.e(262144)) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.76f;
                }
                return ave.E(ave.q1(f3, ave.u0(ave.Ne, wueVar)), wueVar);
        }
    }
}
