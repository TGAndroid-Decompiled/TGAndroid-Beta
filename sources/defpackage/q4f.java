package defpackage;
public final class q4f extends rfe {
    private static final q4f zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        ?? rfeVar = new rfe();
        zzb = rfeVar;
        rfe.k(q4f.class, rfeVar);
    }

    public static void n(q4f q4fVar, boolean z) {
        q4fVar.zzd |= 8;
        q4fVar.zzh = z;
    }

    public static void o(q4f q4fVar, int i) {
        q4fVar.zzd |= 16;
        q4fVar.zzi = i;
    }

    public static void p(q4f q4fVar, long j) {
        q4fVar.zzd |= 4;
        q4fVar.zzg = j;
    }

    public static void q(q4f q4fVar) {
        q4fVar.zzd |= 2;
        q4fVar.zzf = true;
    }

    public static i4f r() {
        return (i4f) zzb.f();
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
            return new ioe(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
