package defpackage;
public final class s1f extends rfe {
    private static final s1f zzb;
    private int zzd;
    private pge zze = coe.e;
    private String zzf = "";
    private boolean zzg;

    static {
        s1f s1fVar = new s1f();
        zzb = s1fVar;
        rfe.k(s1f.class, s1fVar);
    }

    public static void n(s1f s1fVar, boolean z) {
        s1fVar.zzd |= 2;
        s1fVar.zzg = z;
    }

    public static s1f o() {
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
                    return new tde(zzb);
                }
                return new s1f();
            }
            return new ioe(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", i1f.class, "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
