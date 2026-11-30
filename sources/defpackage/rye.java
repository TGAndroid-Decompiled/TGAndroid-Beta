package defpackage;
public final class rye extends p9e {
    private static final rye zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        ?? p9eVar = new p9e();
        zzb = p9eVar;
        p9e.k(rye.class, p9eVar);
    }

    public static void n(rye ryeVar, boolean z) {
        ryeVar.zzd |= 8;
        ryeVar.zzh = z;
    }

    public static void o(rye ryeVar) {
        ryeVar.zzd |= 16;
        ryeVar.zzi = 0;
    }

    public static void p(rye ryeVar, long j) {
        ryeVar.zzd |= 4;
        ryeVar.zzg = j;
    }

    public static void q(rye ryeVar) {
        ryeVar.zzd |= 2;
        ryeVar.zzf = true;
    }

    public static jye r() {
        return (jye) zzb.f();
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
                    return new r7e(zzb);
                }
                return new p9e();
            }
            return new iie(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
