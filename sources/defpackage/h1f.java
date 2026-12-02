package defpackage;
public final class h1f extends lde {
    private static final h1f zzb;
    private int zzd;
    private nue zze;
    private long zzf;

    static {
        ?? ldeVar = new lde();
        zzb = ldeVar;
        lde.k(h1f.class, ldeVar);
    }

    public static void n(h1f h1fVar, nue nueVar) {
        h1fVar.zze = nueVar;
        h1fVar.zzd |= 1;
    }

    public static void o(h1f h1fVar, long j) {
        h1fVar.zzd |= 2;
        h1fVar.zzf = j;
    }

    public static w0f p() {
        return (w0f) zzb.f();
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
            return new dme(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
