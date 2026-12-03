package defpackage;
public final class nm0 implements lm0 {
    public final byte a;
    public final stb b;

    public nm0(stb stbVar, byte b) {
        this.a = b;
        this.b = stbVar;
    }

    @Override
    public final int l(stb stbVar, boolean z) {
        float f;
        float f2;
        int i;
        float f3;
        int i2;
        byte b = this.a;
        stb stbVar2 = this.b;
        switch (b) {
            case 0:
                if (!h0e.d(ygc.t0, stbVar2)) {
                    return mo2.o(wtb.v0(wtb.Je, stbVar), 255);
                }
                if (hc6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                return wtb.p1(f, wtb.v0(wtb.Je, stbVar));
            case 1:
                if (!h0e.d(ygc.t0, stbVar2)) {
                    if (z) {
                        i = wtb.s8;
                    } else {
                        i = wtb.Te;
                    }
                    return mo2.o(wtb.v0(i, stbVar), 255);
                }
                if (hc6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return wtb.p1(f2, wtb.v0(wtb.Te, stbVar));
            default:
                if (!h0e.d(ygc.t0, stbVar2)) {
                    if (z) {
                        i2 = wtb.s8;
                    } else {
                        i2 = wtb.Te;
                    }
                    return mo2.o(wtb.v0(i2, stbVar), 255);
                }
                if (hc6.e(262144)) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.76f;
                }
                return wtb.p1(f3, wtb.v0(wtb.Te, stbVar));
        }
    }
}
