package defpackage;
public final class pcf extends umf {
    private static final pcf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        ?? umfVar = new umf();
        zzb = umfVar;
        umf.e(pcf.class, umfVar);
    }

    public static ncf l() {
        return (ncf) zzb.j();
    }

    public static void m(pcf pcfVar, int i) {
        pcfVar.zzd |= 2;
        pcfVar.zzf = i;
    }

    public static void n(pcf pcfVar, int i) {
        pcfVar.zzd |= 4;
        pcfVar.zzg = i;
    }

    public static void o(pcf pcfVar, int i) {
        pcfVar.zzd |= 8;
        pcfVar.zzh = i;
    }

    public static void p(pcf pcfVar, int i) {
        pcfVar.zze = i - 1;
        pcfVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, umf umfVar) {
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
                    return new tmf(zzb);
                }
                return new umf();
            }
            return new rof(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", jh5.x, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
