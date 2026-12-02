package defpackage;
public final class nte extends lde {
    private static final nte zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        nte nteVar = new nte();
        zzb = nteVar;
        lde.k(nte.class, nteVar);
    }

    public static void o(nte nteVar, lve lveVar) {
        nteVar.zzh = lveVar.a;
        nteVar.zzd |= 2;
    }

    public static void p(nte nteVar, nze nzeVar) {
        nteVar.zzf = nzeVar;
        nteVar.zze = 4;
    }

    public static void q(nte nteVar, l2f l2fVar) {
        nteVar.zzf = l2fVar;
        nteVar.zze = 3;
    }

    public static void r(nte nteVar, int i) {
        nteVar.zzg = i - 1;
        nteVar.zzd |= 1;
    }

    public static vse s() {
        return (vse) zzb.f();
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
                    return new nbe(zzb);
                }
                return new nte();
            }
            return new dme(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", h2e.c, txe.class, l2f.class, nze.class, "zzh", h2e.e});
        }
        return (byte) 1;
    }

    public final nze n() {
        if (this.zze == 4) {
            return (nze) this.zzf;
        }
        return nze.o();
    }
}
