package defpackage;
public final class kai extends pki {
    private static final kai zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        ?? pkiVar = new pki();
        zzb = pkiVar;
        pki.e(kai.class, pkiVar);
    }

    public static iai l() {
        return (iai) zzb.j();
    }

    public static void m(kai kaiVar, int i) {
        kaiVar.zzd |= 2;
        kaiVar.zzf = i;
    }

    public static void n(kai kaiVar, int i) {
        kaiVar.zzd |= 4;
        kaiVar.zzg = i;
    }

    public static void o(kai kaiVar, int i) {
        kaiVar.zzd |= 8;
        kaiVar.zzh = i;
    }

    public static void p(kai kaiVar, int i) {
        kaiVar.zze = i - 1;
        kaiVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, pki pkiVar) {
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
                    return new oki(zzb);
                }
                return new pki();
            }
            return new mmi(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", ach.w, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
