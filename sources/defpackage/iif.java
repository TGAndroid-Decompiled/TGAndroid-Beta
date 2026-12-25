package defpackage;
public final class iif extends jte {
    private static final iif zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        ?? jteVar = new jte();
        zzb = jteVar;
        jte.k(iif.class, jteVar);
    }

    public static void n(iif iifVar, boolean z) {
        iifVar.zzd |= 8;
        iifVar.zzh = z;
    }

    public static void o(iif iifVar) {
        iifVar.zzd |= 16;
        iifVar.zzi = 0;
    }

    public static void p(iif iifVar, long j) {
        iifVar.zzd |= 4;
        iifVar.zzg = j;
    }

    public static void q(iif iifVar) {
        iifVar.zzd |= 2;
        iifVar.zzf = true;
    }

    public static aif r() {
        return (aif) zzb.f();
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
                    return new lre(zzb);
                }
                return new jte();
            }
            return new a2f(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
