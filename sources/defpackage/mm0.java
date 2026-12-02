package defpackage;
public final class mm0 implements km0 {
    public final byte a;
    public final stb b;

    public mm0(stb stbVar, byte b) {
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
                if (!i0e.d(ygc.t0, stbVar2)) {
                    return lo2.o(xtb.v0(xtb.Je, stbVar), 255);
                }
                if (gc6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                return xtb.p1(f, xtb.v0(xtb.Je, stbVar));
            case 1:
                if (!i0e.d(ygc.t0, stbVar2)) {
                    if (z) {
                        i = xtb.s8;
                    } else {
                        i = xtb.Te;
                    }
                    return lo2.o(xtb.v0(i, stbVar), 255);
                }
                if (gc6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return xtb.p1(f2, xtb.v0(xtb.Te, stbVar));
            default:
                if (!i0e.d(ygc.t0, stbVar2)) {
                    if (z) {
                        i2 = xtb.s8;
                    } else {
                        i2 = xtb.Te;
                    }
                    return lo2.o(xtb.v0(i2, stbVar), 255);
                }
                if (gc6.e(262144)) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.76f;
                }
                return xtb.p1(f3, xtb.v0(xtb.Te, stbVar));
        }
    }
}
