package defpackage;
public final class j6f extends jhe {
    private static final j6f zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        ?? jheVar = new jhe();
        zzb = jheVar;
        jhe.k(j6f.class, jheVar);
    }

    public static void n(j6f j6fVar, boolean z) {
        j6fVar.zzd |= 8;
        j6fVar.zzh = z;
    }

    public static void o(j6f j6fVar, int i) {
        j6fVar.zzd |= 16;
        j6fVar.zzi = i;
    }

    public static void p(j6f j6fVar, long j) {
        j6fVar.zzd |= 4;
        j6fVar.zzg = j;
    }

    public static void q(j6f j6fVar) {
        j6fVar.zzd |= 2;
        j6fVar.zzf = true;
    }

    public static b6f r() {
        return (b6f) zzb.f();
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
            return new bqe(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
