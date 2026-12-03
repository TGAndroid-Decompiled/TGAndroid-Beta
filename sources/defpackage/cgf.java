package defpackage;
public final class cgf extends cqf {
    private static final cgf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        ?? cqfVar = new cqf();
        zzb = cqfVar;
        cqf.e(cgf.class, cqfVar);
    }

    public static agf l() {
        return (agf) zzb.j();
    }

    public static void m(cgf cgfVar, int i) {
        cgfVar.zzd |= 2;
        cgfVar.zzf = i;
    }

    public static void n(cgf cgfVar, int i) {
        cgfVar.zze = i - 1;
        cgfVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, cqf cqfVar) {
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
                    return new bqf(zzb);
                }
                return new cqf();
            }
            return new zrf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", wgf.y, "zzf"});
        }
        return (byte) 1;
    }
}
