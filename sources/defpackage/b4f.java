package defpackage;
public final class b4f extends afe {
    private static final b4f zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        ?? afeVar = new afe();
        zzb = afeVar;
        afe.k(b4f.class, afeVar);
    }

    public static void n(b4f b4fVar, boolean z) {
        b4fVar.zzd |= 8;
        b4fVar.zzh = z;
    }

    public static void o(b4f b4fVar, int i) {
        b4fVar.zzd |= 16;
        b4fVar.zzi = i;
    }

    public static void p(b4f b4fVar, long j) {
        b4fVar.zzd |= 4;
        b4fVar.zzg = j;
    }

    public static void q(b4f b4fVar) {
        b4fVar.zzd |= 2;
        b4fVar.zzf = true;
    }

    public static t3f r() {
        return (t3f) zzb.f();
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
                    return new cde(zzb);
                }
                return new afe();
            }
            return new rne(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
