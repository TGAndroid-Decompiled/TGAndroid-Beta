package defpackage;
public final class r5f extends vhe {
    private static final r5f zzb;
    private int zzd;
    private xye zze;
    private long zzf;

    static {
        ?? vheVar = new vhe();
        zzb = vheVar;
        vhe.k(r5f.class, vheVar);
    }

    public static void n(r5f r5fVar, xye xyeVar) {
        r5fVar.zze = xyeVar;
        r5fVar.zzd |= 1;
    }

    public static void o(r5f r5fVar, long j) {
        r5fVar.zzd |= 2;
        r5fVar.zzf = j;
    }

    public static g5f p() {
        return (g5f) zzb.f();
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
            return new nqe(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
