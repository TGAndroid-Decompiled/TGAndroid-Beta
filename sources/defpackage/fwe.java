package defpackage;
public final class fwe extends dae {
    private static final fwe zzb;
    private int zzd;
    private bbe zze = pie.e;
    private String zzf = "";
    private boolean zzg;

    static {
        fwe fweVar = new fwe();
        zzb = fweVar;
        dae.k(fwe.class, fweVar);
    }

    public static void n(fwe fweVar, boolean z) {
        fweVar.zzd |= 2;
        fweVar.zzg = z;
    }

    public static fwe o() {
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
                    return new f8e(zzb);
                }
                return new fwe();
            }
            return new vie(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", vve.class, "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
