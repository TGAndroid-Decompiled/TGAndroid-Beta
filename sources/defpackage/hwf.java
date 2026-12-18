package defpackage;
public final class hwf extends v4g {
    private static final hwf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        hwf hwfVar = new hwf();
        zzb = hwfVar;
        v4g.e(hwf.class, hwfVar);
    }

    public static fwf l() {
        return (fwf) zzb.j();
    }

    public static void m(hwf hwfVar, String str) {
        str.getClass();
        hwfVar.zzd |= 1;
        hwfVar.zze = str;
    }

    @Override
    public final Object h(int i, v4g v4gVar) {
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
                    return new u4g(zzb);
                }
                return new hwf();
            }
            return new s6g(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
