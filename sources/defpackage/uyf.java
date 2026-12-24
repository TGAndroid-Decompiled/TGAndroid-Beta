package defpackage;
public final class uyf extends h7g {
    private static final uyf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        uyf uyfVar = new uyf();
        zzb = uyfVar;
        h7g.e(uyf.class, uyfVar);
    }

    public static syf l() {
        return (syf) zzb.j();
    }

    public static void m(uyf uyfVar, String str) {
        str.getClass();
        uyfVar.zzd |= 1;
        uyfVar.zze = str;
    }

    @Override
    public final Object h(int i, h7g h7gVar) {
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
                    return new g7g(zzb);
                }
                return new uyf();
            }
            return new e9g(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
