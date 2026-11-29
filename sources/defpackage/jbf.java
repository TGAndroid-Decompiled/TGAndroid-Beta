package defpackage;
public final class jbf extends umf {
    private static final jbf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        jbf jbfVar = new jbf();
        zzb = jbfVar;
        umf.e(jbf.class, jbfVar);
    }

    public static gbf l() {
        return (gbf) zzb.j();
    }

    public static void m(jbf jbfVar, String str) {
        str.getClass();
        jbfVar.zzd |= 1;
        jbfVar.zze = str;
    }

    public static void n(jbf jbfVar, String str) {
        str.getClass();
        jbfVar.zzd |= 2;
        jbfVar.zzf = str;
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
                return new jbf();
            }
            return new rof(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
