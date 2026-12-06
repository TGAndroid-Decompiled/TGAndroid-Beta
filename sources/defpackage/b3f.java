package defpackage;
public final class b3f extends ffe {
    private static final b3f zzb;
    private int zzd;
    private hwe zze;
    private long zzf;

    static {
        ?? ffeVar = new ffe();
        zzb = ffeVar;
        ffe.k(b3f.class, ffeVar);
    }

    public static void n(b3f b3fVar, hwe hweVar) {
        b3fVar.zze = hweVar;
        b3fVar.zzd |= 1;
    }

    public static void o(b3f b3fVar, long j) {
        b3fVar.zzd |= 2;
        b3fVar.zzf = j;
    }

    public static q2f p() {
        return (q2f) zzb.f();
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
                    return new hde(zzb);
                }
                return new ffe();
            }
            return new xne(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
