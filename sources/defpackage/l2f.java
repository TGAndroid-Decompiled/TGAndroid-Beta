package defpackage;
public final class l2f extends lde {
    private static final l2f zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        ?? ldeVar = new lde();
        zzb = ldeVar;
        lde.k(l2f.class, ldeVar);
    }

    public static void n(l2f l2fVar, boolean z) {
        l2fVar.zzd |= 8;
        l2fVar.zzh = z;
    }

    public static void o(l2f l2fVar, int i) {
        l2fVar.zzd |= 16;
        l2fVar.zzi = i;
    }

    public static void p(l2f l2fVar, long j) {
        l2fVar.zzd |= 4;
        l2fVar.zzg = j;
    }

    public static void q(l2f l2fVar) {
        l2fVar.zzd |= 2;
        l2fVar.zzf = true;
    }

    public static d2f r() {
        return (d2f) zzb.f();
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
                    return new nbe(zzb);
                }
                return new lde();
            }
            return new dme(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
