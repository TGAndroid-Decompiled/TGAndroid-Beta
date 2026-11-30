package defpackage;
public final class k0f extends jbe {
    private static final k0f zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        ?? jbeVar = new jbe();
        zzb = jbeVar;
        jbe.k(k0f.class, jbeVar);
    }

    public static void n(k0f k0fVar, boolean z) {
        k0fVar.zzd |= 8;
        k0fVar.zzh = z;
    }

    public static void o(k0f k0fVar) {
        k0fVar.zzd |= 16;
        k0fVar.zzi = 0;
    }

    public static void p(k0f k0fVar, long j) {
        k0fVar.zzd |= 4;
        k0fVar.zzg = j;
    }

    public static void q(k0f k0fVar) {
        k0fVar.zzd |= 2;
        k0fVar.zzf = true;
    }

    public static c0f r() {
        return (c0f) zzb.f();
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
                    return new l9e(zzb);
                }
                return new jbe();
            }
            return new bke(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
