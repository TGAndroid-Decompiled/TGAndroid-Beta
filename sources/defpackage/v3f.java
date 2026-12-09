package defpackage;
public final class v3f extends yfe {
    private static final v3f zzb;
    private int zzd;
    private axe zze;
    private long zzf;

    static {
        ?? yfeVar = new yfe();
        zzb = yfeVar;
        yfe.k(v3f.class, yfeVar);
    }

    public static void n(v3f v3fVar, axe axeVar) {
        v3fVar.zze = axeVar;
        v3fVar.zzd |= 1;
    }

    public static void o(v3f v3fVar, long j) {
        v3fVar.zzd |= 2;
        v3fVar.zzf = j;
    }

    public static k3f p() {
        return (k3f) zzb.f();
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
                    return new aee(zzb);
                }
                return new yfe();
            }
            return new qoe(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
