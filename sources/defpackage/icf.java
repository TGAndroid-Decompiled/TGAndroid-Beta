package defpackage;
public final class icf extends imf {
    private static final icf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        ?? imfVar = new imf();
        zzb = imfVar;
        imf.e(icf.class, imfVar);
    }

    public static gcf l() {
        return (gcf) zzb.j();
    }

    public static void m(icf icfVar, int i) {
        icfVar.zzd |= 2;
        icfVar.zzf = i;
    }

    public static void n(icf icfVar, int i) {
        icfVar.zze = i - 1;
        icfVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, imf imfVar) {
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
                    return new hmf(zzb);
                }
                return new imf();
            }
            return new fof(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", cdf.y, "zzf"});
        }
        return (byte) 1;
    }
}
