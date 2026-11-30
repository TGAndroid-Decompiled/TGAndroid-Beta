package defpackage;
public final class pl0 implements nl0 {
    public final byte a;
    public final kqb b;

    public pl0(kqb kqbVar, byte b) {
        this.a = b;
        this.b = kqbVar;
    }

    @Override
    public final int k(kqb kqbVar, boolean z) {
        float f;
        float f2;
        int i;
        float f3;
        int i2;
        byte b = this.a;
        kqb kqbVar2 = this.b;
        switch (b) {
            case 0:
                if (!awd.d(pdc.t0, kqbVar2)) {
                    return en2.o(pqb.v0(pqb.Je, kqbVar), 255);
                }
                if (l96.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                return pqb.p1(f, pqb.v0(pqb.Je, kqbVar));
            case 1:
                if (!awd.d(pdc.t0, kqbVar2)) {
                    if (z) {
                        i = pqb.s8;
                    } else {
                        i = pqb.Te;
                    }
                    return en2.o(pqb.v0(i, kqbVar), 255);
                }
                if (l96.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return pqb.p1(f2, pqb.v0(pqb.Te, kqbVar));
            default:
                if (!awd.d(pdc.t0, kqbVar2)) {
                    if (z) {
                        i2 = pqb.s8;
                    } else {
                        i2 = pqb.Te;
                    }
                    return en2.o(pqb.v0(i2, kqbVar), 255);
                }
                if (l96.e(262144)) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.76f;
                }
                return pqb.p1(f3, pqb.v0(pqb.Te, kqbVar));
        }
    }
}
