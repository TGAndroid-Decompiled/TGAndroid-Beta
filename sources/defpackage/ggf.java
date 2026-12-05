package defpackage;
public final class ggf extends rrf {
    private static final ggf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        ggf ggfVar = new ggf();
        zzb = ggfVar;
        rrf.e(ggf.class, ggfVar);
    }

    public static dgf l() {
        return (dgf) zzb.j();
    }

    public static void m(ggf ggfVar, String str) {
        str.getClass();
        ggfVar.zzd |= 1;
        ggfVar.zze = str;
    }

    public static void n(ggf ggfVar, String str) {
        str.getClass();
        ggfVar.zzd |= 2;
        ggfVar.zzf = str;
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
                return new ggf();
            }
            return new otf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
