package defpackage;
public final class rjf extends sue {
    private static final rjf zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        ?? sueVar = new sue();
        zzb = sueVar;
        sue.k(rjf.class, sueVar);
    }

    public static void n(rjf rjfVar, boolean z) {
        rjfVar.zzd |= 8;
        rjfVar.zzh = z;
    }

    public static void o(rjf rjfVar) {
        rjfVar.zzd |= 16;
        rjfVar.zzi = 0;
    }

    public static void p(rjf rjfVar, long j) {
        rjfVar.zzd |= 4;
        rjfVar.zzg = j;
    }

    public static void q(rjf rjfVar) {
        rjfVar.zzd |= 2;
        rjfVar.zzf = true;
    }

    public static jjf r() {
        return (jjf) zzb.f();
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
                    return new use(zzb);
                }
                return new sue();
            }
            return new j3f(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
