package defpackage;
public final class jpf extends xxf {
    private static final jpf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        jpf jpfVar = new jpf();
        zzb = jpfVar;
        xxf.e(jpf.class, jpfVar);
    }

    public static hpf l() {
        return (hpf) zzb.j();
    }

    public static void m(jpf jpfVar, String str) {
        str.getClass();
        jpfVar.zzd |= 1;
        jpfVar.zze = str;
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
                return new jpf();
            }
            return new uzf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
