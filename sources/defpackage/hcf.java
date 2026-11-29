package defpackage;
public final class hcf extends umf {
    private static final hcf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? umfVar = new umf();
        zzb = umfVar;
        umf.e(hcf.class, umfVar);
    }

    public static fcf l() {
        return (fcf) zzb.j();
    }

    public static void m(hcf hcfVar, int i) {
        hcfVar.zzd |= 2;
        hcfVar.zzf = i;
    }

    public static void n(hcf hcfVar, int i) {
        hcfVar.zzd |= 4;
        hcfVar.zzg = i;
    }

    public static void o(hcf hcfVar, boolean z) {
        hcfVar.zzd |= 8;
        hcfVar.zzh = z;
    }

    public static void p(hcf hcfVar, int i) {
        hcfVar.zze = i - 1;
        hcfVar.zzd |= 1;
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
            return new rof(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", yk2.x, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
