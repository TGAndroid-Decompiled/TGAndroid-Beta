package defpackage;
public final class c9f extends gle {
    private static final c9f zzb;
    private int zzd;
    private h2f zze;
    private long zzf;

    static {
        ?? gleVar = new gle();
        zzb = gleVar;
        gle.k(c9f.class, gleVar);
    }

    public static void n(c9f c9fVar, h2f h2fVar) {
        c9fVar.zze = h2fVar;
        c9fVar.zzd |= 1;
    }

    public static void o(c9f c9fVar, long j) {
        c9fVar.zzd |= 2;
        c9fVar.zzf = j;
    }

    public static r8f p() {
        return (r8f) zzb.f();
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
                return new gle();
            }
            return new xte(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
