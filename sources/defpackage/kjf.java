package defpackage;
public final class kjf extends xrf {
    private static final kjf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        kjf kjfVar = new kjf();
        zzb = kjfVar;
        xrf.e(kjf.class, kjfVar);
    }

    public static ijf l() {
        return (ijf) zzb.j();
    }

    public static void m(kjf kjfVar, String str) {
        str.getClass();
        kjfVar.zzd |= 1;
        kjfVar.zze = str;
    }

    @Override
    public final Object h(int i, xrf xrfVar) {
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
                    return new wrf(zzb);
                }
                return new kjf();
            }
            return new utf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
