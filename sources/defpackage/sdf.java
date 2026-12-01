package defpackage;
public final class sdf extends dpf {
    private static final sdf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        sdf sdfVar = new sdf();
        zzb = sdfVar;
        dpf.e(sdf.class, sdfVar);
    }

    public static pdf l() {
        return (pdf) zzb.j();
    }

    public static void m(sdf sdfVar, String str) {
        str.getClass();
        sdfVar.zzd |= 1;
        sdfVar.zze = str;
    }

    public static void n(sdf sdfVar, String str) {
        str.getClass();
        sdfVar.zzd |= 2;
        sdfVar.zzf = str;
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
                return new sdf();
            }
            return new arf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
