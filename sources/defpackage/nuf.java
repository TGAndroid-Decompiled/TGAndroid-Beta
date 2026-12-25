package defpackage;
public final class nuf extends y5g {
    private static final nuf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        nuf nufVar = new nuf();
        zzb = nufVar;
        y5g.e(nuf.class, nufVar);
    }

    public static kuf l() {
        return (kuf) zzb.j();
    }

    public static void m(nuf nufVar, String str) {
        str.getClass();
        nufVar.zzd |= 1;
        nufVar.zze = str;
    }

    public static void n(nuf nufVar, String str) {
        str.getClass();
        nufVar.zzd |= 2;
        nufVar.zzf = str;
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
                return new nuf();
            }
            return new v7g(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
