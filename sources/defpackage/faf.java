package defpackage;
public final class faf extends gle {
    private static final faf zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        ?? gleVar = new gle();
        zzb = gleVar;
        gle.k(faf.class, gleVar);
    }

    public static void n(faf fafVar, boolean z) {
        fafVar.zzd |= 8;
        fafVar.zzh = z;
    }

    public static void o(faf fafVar) {
        fafVar.zzd |= 16;
        fafVar.zzi = 0;
    }

    public static void p(faf fafVar, long j) {
        fafVar.zzd |= 4;
        fafVar.zzg = j;
    }

    public static void q(faf fafVar) {
        fafVar.zzd |= 2;
        fafVar.zzf = true;
    }

    public static x9f r() {
        return (x9f) zzb.f();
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
                    return new ije(zzb);
                }
                return new gle();
            }
            return new xte(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
