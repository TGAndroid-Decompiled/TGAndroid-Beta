package defpackage;
public final class qgf extends dpf {
    private static final qgf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        qgf qgfVar = new qgf();
        zzb = qgfVar;
        dpf.e(qgf.class, qgfVar);
    }

    public static ogf l() {
        return (ogf) zzb.j();
    }

    public static void m(qgf qgfVar, String str) {
        str.getClass();
        qgfVar.zzd |= 1;
        qgfVar.zze = str;
    }

    @Override
    public final Object h(int i, dpf dpfVar) {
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
                    return new cpf(zzb);
                }
                return new qgf();
            }
            return new arf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
