package defpackage;
public final class f4f extends ffe {
    private static final f4f zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        ?? ffeVar = new ffe();
        zzb = ffeVar;
        ffe.k(f4f.class, ffeVar);
    }

    public static void n(f4f f4fVar, boolean z) {
        f4fVar.zzd |= 8;
        f4fVar.zzh = z;
    }

    public static void o(f4f f4fVar, int i) {
        f4fVar.zzd |= 16;
        f4fVar.zzi = i;
    }

    public static void p(f4f f4fVar, long j) {
        f4fVar.zzd |= 4;
        f4fVar.zzg = j;
    }

    public static void q(f4f f4fVar) {
        f4fVar.zzd |= 2;
        f4fVar.zzf = true;
    }

    public static x3f r() {
        return (x3f) zzb.f();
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
            return new xne(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
