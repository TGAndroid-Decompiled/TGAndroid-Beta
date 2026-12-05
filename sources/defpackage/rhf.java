package defpackage;
public final class rhf extends rrf {
    private static final rhf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        ?? rrfVar = new rrf();
        zzb = rrfVar;
        rrf.e(rhf.class, rrfVar);
    }

    public static phf l() {
        return (phf) zzb.j();
    }

    public static void m(rhf rhfVar, int i) {
        rhfVar.zzd |= 2;
        rhfVar.zzf = i;
    }

    public static void n(rhf rhfVar, int i) {
        rhfVar.zze = i - 1;
        rhfVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, rrf rrfVar) {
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
                    return new qrf(zzb);
                }
                return new rrf();
            }
            return new otf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", lif.y, "zzf"});
        }
        return (byte) 1;
    }
}
