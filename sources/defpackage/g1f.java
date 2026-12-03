package defpackage;
public final class g1f extends kde {
    private static final g1f zzb;
    private int zzd;
    private mue zze;
    private long zzf;

    static {
        ?? kdeVar = new kde();
        zzb = kdeVar;
        kde.k(g1f.class, kdeVar);
    }

    public static void n(g1f g1fVar, mue mueVar) {
        g1fVar.zze = mueVar;
        g1fVar.zzd |= 1;
    }

    public static void o(g1f g1fVar, long j) {
        g1fVar.zzd |= 2;
        g1fVar.zzf = j;
    }

    public static v0f p() {
        return (v0f) zzb.f();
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
                    return new mbe(zzb);
                }
                return new kde();
            }
            return new cme(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
