package defpackage;
public final class hve extends ffe {
    private static final hve zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        hve hveVar = new hve();
        zzb = hveVar;
        ffe.k(hve.class, hveVar);
    }

    public static void o(hve hveVar, fxe fxeVar) {
        hveVar.zzh = fxeVar.a;
        hveVar.zzd |= 2;
    }

    public static void p(hve hveVar, h1f h1fVar) {
        hveVar.zzf = h1fVar;
        hveVar.zze = 4;
    }

    public static void q(hve hveVar, f4f f4fVar) {
        hveVar.zzf = f4fVar;
        hveVar.zze = 3;
    }

    public static void r(hve hveVar, int i) {
        hveVar.zzg = i - 1;
        hveVar.zzd |= 1;
    }

    public static pue s() {
        return (pue) zzb.f();
    }

    @Override
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            return zzb;
                        }
                        throw null;
                    }
                    return new hde(zzb);
                }
                return new hve();
            }
            return new xne(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", b4e.c, nze.class, f4f.class, h1f.class, "zzh", b4e.e});
        }
        return (byte) 1;
    }

    public final h1f n() {
        if (this.zze == 4) {
            return (h1f) this.zzf;
        }
        return h1f.o();
    }
}
