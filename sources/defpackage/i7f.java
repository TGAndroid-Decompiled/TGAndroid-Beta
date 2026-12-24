package defpackage;
public final class i7f extends gle {
    private static final i7f zzb;
    private int zzd;
    private eme zze = rte.e;
    private String zzf = "";
    private boolean zzg;

    static {
        i7f i7fVar = new i7f();
        zzb = i7fVar;
        gle.k(i7f.class, i7fVar);
    }

    public static void n(i7f i7fVar, boolean z) {
        i7fVar.zzd |= 2;
        i7fVar.zzg = z;
    }

    public static i7f o() {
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
                    return new ije(zzb);
                }
                return new i7f();
            }
            return new xte(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", y6f.class, "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
