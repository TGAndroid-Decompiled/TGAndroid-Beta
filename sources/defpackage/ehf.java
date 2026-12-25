package defpackage;
public final class ehf extends jte {
    private static final ehf zzb;
    private int zzd;
    private kaf zze;
    private long zzf;

    static {
        ?? jteVar = new jte();
        zzb = jteVar;
        jte.k(ehf.class, jteVar);
    }

    public static void n(ehf ehfVar, kaf kafVar) {
        ehfVar.zze = kafVar;
        ehfVar.zzd |= 1;
    }

    public static void o(ehf ehfVar, long j) {
        ehfVar.zzd |= 2;
        ehfVar.zzf = j;
    }

    public static tgf p() {
        return (tgf) zzb.f();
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
            return new a2f(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
