package defpackage;
public final class kff extends jte {
    private static final kff zzb;
    private int zzd;
    private hue zze = u1f.e;
    private String zzf = "";
    private boolean zzg;

    static {
        kff kffVar = new kff();
        zzb = kffVar;
        jte.k(kff.class, kffVar);
    }

    public static void n(kff kffVar, boolean z) {
        kffVar.zzd |= 2;
        kffVar.zzg = z;
    }

    public static kff o() {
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
                    return new lre(zzb);
                }
                return new kff();
            }
            return new a2f(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", aff.class, "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
