package defpackage;
public final class tve extends p9e {
    private static final tve zzb;
    private int zzd;
    private nae zze = cie.e;
    private String zzf = "";
    private boolean zzg;

    static {
        tve tveVar = new tve();
        zzb = tveVar;
        p9e.k(tve.class, tveVar);
    }

    public static void n(tve tveVar, boolean z) {
        tveVar.zzd |= 2;
        tveVar.zzg = z;
    }

    public static tve o() {
        return zzb;
    }

    @Override
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            return zzb;
                        }
                        throw null;
                    }
                    return new r7e(zzb);
                }
                return new tve();
            }
            return new iie(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", jve.class, "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
