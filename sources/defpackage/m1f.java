package defpackage;
public final class m1f extends lce {
    private static final m1f zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        ?? lceVar = new lce();
        zzb = lceVar;
        lce.k(m1f.class, lceVar);
    }

    public static void n(m1f m1fVar, boolean z) {
        m1fVar.zzd |= 8;
        m1fVar.zzh = z;
    }

    public static void o(m1f m1fVar, int i) {
        m1fVar.zzd |= 16;
        m1fVar.zzi = i;
    }

    public static void p(m1f m1fVar, long j) {
        m1fVar.zzd |= 4;
        m1fVar.zzg = j;
    }

    public static void q(m1f m1fVar) {
        m1fVar.zzd |= 2;
        m1fVar.zzf = true;
    }

    public static e1f r() {
        return (e1f) zzb.f();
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
                    return new nae(zzb);
                }
                return new lce();
            }
            return new dle(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
