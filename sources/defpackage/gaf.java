package defpackage;
public final class gaf extends gle {
    private static final gaf zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        ?? gleVar = new gle();
        zzb = gleVar;
        gle.k(gaf.class, gleVar);
    }

    public static void n(gaf gafVar, boolean z) {
        gafVar.zzd |= 8;
        gafVar.zzh = z;
    }

    public static void o(gaf gafVar) {
        gafVar.zzd |= 16;
        gafVar.zzi = 0;
    }

    public static void p(gaf gafVar, long j) {
        gafVar.zzd |= 4;
        gafVar.zzg = j;
    }

    public static void q(gaf gafVar) {
        gafVar.zzd |= 2;
        gafVar.zzf = true;
    }

    public static y9f r() {
        return (y9f) zzb.f();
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
