package defpackage;
public final class p5f extends the {
    private static final p5f zzb;
    private int zzd;
    private vye zze;
    private long zzf;

    static {
        ?? theVar = new the();
        zzb = theVar;
        the.k(p5f.class, theVar);
    }

    public static void n(p5f p5fVar, vye vyeVar) {
        p5fVar.zze = vyeVar;
        p5fVar.zzd |= 1;
    }

    public static void o(p5f p5fVar, long j) {
        p5fVar.zzd |= 2;
        p5fVar.zzf = j;
    }

    public static e5f p() {
        return (e5f) zzb.f();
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
                    return new vfe(zzb);
                }
                return new the();
            }
            return new lqe(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
