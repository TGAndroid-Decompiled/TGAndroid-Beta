package defpackage;
public final class ejf extends rrf {
    private static final ejf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        ejf ejfVar = new ejf();
        zzb = ejfVar;
        rrf.e(ejf.class, ejfVar);
    }

    public static cjf l() {
        return (cjf) zzb.j();
    }

    public static void m(ejf ejfVar, String str) {
        str.getClass();
        ejfVar.zzd |= 1;
        ejfVar.zze = str;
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
                return new ejf();
            }
            return new otf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
