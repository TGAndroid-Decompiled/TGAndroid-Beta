package defpackage;
public final class on0 implements mn0 {
    public final byte a;
    public final wie b;

    public on0(wie wieVar, byte b) {
        this.a = b;
        this.b = wieVar;
    }

    @Override
    public final int e(wie wieVar, boolean z) {
        float f;
        float f2;
        int i;
        float f3;
        int i2;
        byte b = this.a;
        wie wieVar2 = this.b;
        switch (b) {
            case 0:
                if (!ksg.d(b6f.w0, wieVar2)) {
                    return ro2.p(aje.u0(aje.De, wieVar), 255);
                }
                if (crh.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                return aje.q1(f, aje.u0(aje.De, wieVar));
            case 1:
                if (!ksg.d(b6f.w0, wieVar2)) {
                    if (z) {
                        i = aje.m8;
                    } else {
                        i = aje.Ne;
                    }
                    return ro2.p(aje.u0(i, wieVar), 255);
                }
                if (crh.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return aje.q1(f2, aje.u0(aje.Ne, wieVar));
            default:
                if (!ksg.d(b6f.w0, wieVar2)) {
                    if (z) {
                        i2 = aje.m8;
                    } else {
                        i2 = aje.Ne;
                    }
                    return aje.E(ro2.p(aje.u0(i2, wieVar), 255), wieVar);
                }
                if (crh.e(262144)) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.76f;
                }
                return aje.E(aje.q1(f3, aje.u0(aje.Ne, wieVar)), wieVar);
        }
    }
}
