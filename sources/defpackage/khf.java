package defpackage;
public final class khf extends xrf {
    private static final khf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? xrfVar = new xrf();
        zzb = xrfVar;
        xrf.e(khf.class, xrfVar);
    }

    public static ihf l() {
        return (ihf) zzb.j();
    }

    public static void m(khf khfVar, int i) {
        khfVar.zzd |= 2;
        khfVar.zzf = i;
    }

    public static void n(khf khfVar, int i) {
        khfVar.zzd |= 4;
        khfVar.zzg = i;
    }

    public static void o(khf khfVar, boolean z) {
        khfVar.zzd |= 8;
        khfVar.zzh = z;
    }

    public static void p(khf khfVar, int i) {
        khfVar.zze = i - 1;
        khfVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, xrf xrfVar) {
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
                    return new wrf(zzb);
                }
                return new xrf();
            }
            return new utf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", ll2.x, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
