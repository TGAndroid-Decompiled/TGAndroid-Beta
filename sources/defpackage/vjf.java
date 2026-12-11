package defpackage;
public final class vjf extends isf {
    private static final vjf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        vjf vjfVar = new vjf();
        zzb = vjfVar;
        isf.e(vjf.class, vjfVar);
    }

    public static tjf l() {
        return (tjf) zzb.j();
    }

    public static void m(vjf vjfVar, String str) {
        str.getClass();
        vjfVar.zzd |= 1;
        vjfVar.zze = str;
    }

    @Override
    public final Object h(int i, isf isfVar) {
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
                    return new hsf(zzb);
                }
                return new vjf();
            }
            return new fuf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
