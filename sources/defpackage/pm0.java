package defpackage;
public final class pm0 implements nm0 {
    public final byte a;
    public final wqb b;

    public pm0(wqb wqbVar, byte b) {
        this.a = b;
        this.b = wqbVar;
    }

    @Override
    public final int e(wqb wqbVar, boolean z) {
        float f;
        float f2;
        int i;
        float f3;
        int i2;
        byte b = this.a;
        wqb wqbVar2 = this.b;
        switch (b) {
            case 0:
                if (!swd.d(aec.t0, wqbVar2)) {
                    return co2.p(brb.v0(brb.Je, wqbVar), 255);
                }
                if (ga6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                return brb.p1(f, brb.v0(brb.Je, wqbVar));
            case 1:
                if (!swd.d(aec.t0, wqbVar2)) {
                    if (z) {
                        i = brb.s8;
                    } else {
                        i = brb.Te;
                    }
                    return co2.p(brb.v0(i, wqbVar), 255);
                }
                if (ga6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return brb.p1(f2, brb.v0(brb.Te, wqbVar));
            default:
                if (!swd.d(aec.t0, wqbVar2)) {
                    if (z) {
                        i2 = brb.s8;
                    } else {
                        i2 = brb.Te;
                    }
                    return co2.p(brb.v0(i2, wqbVar), 255);
                }
                if (ga6.e(262144)) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.76f;
                }
                return brb.p1(f3, brb.v0(brb.Te, wqbVar));
        }
    }
}
