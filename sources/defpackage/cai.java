package defpackage;
public final class cai extends pki {
    private static final cai zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? pkiVar = new pki();
        zzb = pkiVar;
        pki.e(cai.class, pkiVar);
    }

    public static aai l() {
        return (aai) zzb.j();
    }

    public static void m(cai caiVar, int i) {
        caiVar.zzd |= 2;
        caiVar.zzf = i;
    }

    public static void n(cai caiVar, int i) {
        caiVar.zzd |= 4;
        caiVar.zzg = i;
    }

    public static void o(cai caiVar, boolean z) {
        caiVar.zzd |= 8;
        caiVar.zzh = z;
    }

    public static void p(cai caiVar, int i) {
        caiVar.zze = i - 1;
        caiVar.zzd |= 1;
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
            return new mmi(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", lo7.w, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
