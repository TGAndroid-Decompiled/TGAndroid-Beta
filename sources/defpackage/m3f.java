package defpackage;
public final class m3f extends rfe {
    private static final m3f zzb;
    private int zzd;
    private swe zze;
    private long zzf;

    static {
        ?? rfeVar = new rfe();
        zzb = rfeVar;
        rfe.k(m3f.class, rfeVar);
    }

    public static void n(m3f m3fVar, swe sweVar) {
        m3fVar.zze = sweVar;
        m3fVar.zzd |= 1;
    }

    public static void o(m3f m3fVar, long j) {
        m3fVar.zzd |= 2;
        m3fVar.zzf = j;
    }

    public static b3f p() {
        return (b3f) zzb.f();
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
                return new rfe();
            }
            return new ioe(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
