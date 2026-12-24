package defpackage;
public final class mmf extends xxf {
    private static final mmf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        mmf mmfVar = new mmf();
        zzb = mmfVar;
        xxf.e(mmf.class, mmfVar);
    }

    public static jmf l() {
        return (jmf) zzb.j();
    }

    public static void m(mmf mmfVar, String str) {
        str.getClass();
        mmfVar.zzd |= 1;
        mmfVar.zze = str;
    }

    public static void n(mmf mmfVar, String str) {
        str.getClass();
        mmfVar.zzd |= 2;
        mmfVar.zzf = str;
    }

    @Override
    public final Object h(int i, xxf xxfVar) {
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
                    return new wxf(zzb);
                }
                return new mmf();
            }
            return new uzf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
