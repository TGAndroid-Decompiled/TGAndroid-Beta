package defpackage;
public final class v3f extends the {
    private static final v3f zzb;
    private int zzd;
    private rie zze = fqe.e;
    private String zzf = "";
    private boolean zzg;

    static {
        v3f v3fVar = new v3f();
        zzb = v3fVar;
        the.k(v3f.class, v3fVar);
    }

    public static void n(v3f v3fVar, boolean z) {
        v3fVar.zzd |= 2;
        v3fVar.zzg = z;
    }

    public static v3f o() {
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
                    return new vfe(zzb);
                }
                return new v3f();
            }
            return new lqe(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", l3f.class, "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
