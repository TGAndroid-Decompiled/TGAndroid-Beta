package defpackage;
public final class lxf extends y5g {
    private static final lxf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        lxf lxfVar = new lxf();
        zzb = lxfVar;
        y5g.e(lxf.class, lxfVar);
    }

    public static jxf l() {
        return (jxf) zzb.j();
    }

    public static void m(lxf lxfVar, String str) {
        str.getClass();
        lxfVar.zzd |= 1;
        lxfVar.zze = str;
    }

    @Override
    public final Object h(int i, y5g y5gVar) {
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
                    return new x5g(zzb);
                }
                return new lxf();
            }
            return new v7g(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
