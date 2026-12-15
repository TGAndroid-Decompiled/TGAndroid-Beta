package defpackage;
public final class f5f extends jhe {
    private static final f5f zzb;
    private int zzd;
    private lye zze;
    private long zzf;

    static {
        ?? jheVar = new jhe();
        zzb = jheVar;
        jhe.k(f5f.class, jheVar);
    }

    public static void n(f5f f5fVar, lye lyeVar) {
        f5fVar.zze = lyeVar;
        f5fVar.zzd |= 1;
    }

    public static void o(f5f f5fVar, long j) {
        f5fVar.zzd |= 2;
        f5fVar.zzf = j;
    }

    public static u4f p() {
        return (u4f) zzb.f();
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
                return new jhe();
            }
            return new bqe(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
