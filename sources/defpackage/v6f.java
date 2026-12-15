package defpackage;
public final class v6f extends vhe {
    private static final v6f zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        ?? vheVar = new vhe();
        zzb = vheVar;
        vhe.k(v6f.class, vheVar);
    }

    public static void n(v6f v6fVar, boolean z) {
        v6fVar.zzd |= 8;
        v6fVar.zzh = z;
    }

    public static void o(v6f v6fVar, int i) {
        v6fVar.zzd |= 16;
        v6fVar.zzi = i;
    }

    public static void p(v6f v6fVar, long j) {
        v6fVar.zzd |= 4;
        v6fVar.zzg = j;
    }

    public static void q(v6f v6fVar) {
        v6fVar.zzd |= 2;
        v6fVar.zzf = true;
    }

    public static n6f r() {
        return (n6f) zzb.f();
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
                    return new xfe(zzb);
                }
                return new vhe();
            }
            return new nqe(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
