package defpackage;
public final class t6f extends the {
    private static final t6f zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        ?? theVar = new the();
        zzb = theVar;
        the.k(t6f.class, theVar);
    }

    public static void n(t6f t6fVar, boolean z) {
        t6fVar.zzd |= 8;
        t6fVar.zzh = z;
    }

    public static void o(t6f t6fVar, int i) {
        t6fVar.zzd |= 16;
        t6fVar.zzi = i;
    }

    public static void p(t6f t6fVar, long j) {
        t6fVar.zzd |= 4;
        t6fVar.zzg = j;
    }

    public static void q(t6f t6fVar) {
        t6fVar.zzd |= 2;
        t6fVar.zzf = true;
    }

    public static l6f r() {
        return (l6f) zzb.f();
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
                return new the();
            }
            return new lqe(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
