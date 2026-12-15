package defpackage;
public final class l3f extends jhe {
    private static final l3f zzb;
    private int zzd;
    private hie zze = vpe.e;
    private String zzf = "";
    private boolean zzg;

    static {
        l3f l3fVar = new l3f();
        zzb = l3fVar;
        jhe.k(l3f.class, l3fVar);
    }

    public static void n(l3f l3fVar, boolean z) {
        l3fVar.zzd |= 2;
        l3fVar.zzg = z;
    }

    public static l3f o() {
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
                    return new lfe(zzb);
                }
                return new l3f();
            }
            return new bqe(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", b3f.class, "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
