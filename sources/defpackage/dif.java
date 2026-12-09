package defpackage;
public final class dif extends qsf {
    private static final dif zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? qsfVar = new qsf();
        zzb = qsfVar;
        qsf.e(dif.class, qsfVar);
    }

    public static bif l() {
        return (bif) zzb.j();
    }

    public static void m(dif difVar, int i) {
        difVar.zzd |= 2;
        difVar.zzf = i;
    }

    public static void n(dif difVar, int i) {
        difVar.zzd |= 4;
        difVar.zzg = i;
    }

    public static void o(dif difVar, boolean z) {
        difVar.zzd |= 8;
        difVar.zzh = z;
    }

    public static void p(dif difVar, int i) {
        difVar.zze = i - 1;
        difVar.zzd |= 1;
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
            return new nuf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", pl2.x, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
