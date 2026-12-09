package defpackage;
public final class lif extends qsf {
    private static final lif zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        ?? qsfVar = new qsf();
        zzb = qsfVar;
        qsf.e(lif.class, qsfVar);
    }

    public static jif l() {
        return (jif) zzb.j();
    }

    public static void m(lif lifVar, int i) {
        lifVar.zzd |= 2;
        lifVar.zzf = i;
    }

    public static void n(lif lifVar, int i) {
        lifVar.zzd |= 4;
        lifVar.zzg = i;
    }

    public static void o(lif lifVar, int i) {
        lifVar.zzd |= 8;
        lifVar.zzh = i;
    }

    public static void p(lif lifVar, int i) {
        lifVar.zze = i - 1;
        lifVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, qsf qsfVar) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return null;
                        }
                        return zzb;
                    }
                    return new psf(zzb);
                }
                return new qsf();
            }
            return new nuf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", dl5.x, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
