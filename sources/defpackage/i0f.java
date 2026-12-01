package defpackage;
public final class i0f extends lce {
    private static final i0f zzb;
    private int zzd;
    private nte zze;
    private long zzf;

    static {
        ?? lceVar = new lce();
        zzb = lceVar;
        lce.k(i0f.class, lceVar);
    }

    public static void n(i0f i0fVar, nte nteVar) {
        i0fVar.zze = nteVar;
        i0fVar.zzd |= 1;
    }

    public static void o(i0f i0fVar, long j) {
        i0fVar.zzd |= 2;
        i0fVar.zzf = j;
    }

    public static xze p() {
        return (xze) zzb.f();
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
                    return new nae(zzb);
                }
                return new lce();
            }
            return new dle(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
