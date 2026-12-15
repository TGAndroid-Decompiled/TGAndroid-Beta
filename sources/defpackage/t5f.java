package defpackage;
public final class t5f extends xhe {
    private static final t5f zzb;
    private int zzd;
    private zye zze;
    private long zzf;

    static {
        ?? xheVar = new xhe();
        zzb = xheVar;
        xhe.k(t5f.class, xheVar);
    }

    public static void n(t5f t5fVar, zye zyeVar) {
        t5fVar.zze = zyeVar;
        t5fVar.zzd |= 1;
    }

    public static void o(t5f t5fVar, long j) {
        t5fVar.zzd |= 2;
        t5fVar.zzf = j;
    }

    public static i5f p() {
        return (i5f) zzb.f();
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
                    return new zfe(zzb);
                }
                return new xhe();
            }
            return new pqe(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
