package defpackage;
public final class t1h extends ydg {
    private static final t1h zzb;
    private int zzd;
    private zug zze;
    private long zzf;

    static {
        ?? ydgVar = new ydg();
        zzb = ydgVar;
        ydg.k(t1h.class, ydgVar);
    }

    public static void n(t1h t1hVar, zug zugVar) {
        t1hVar.zze = zugVar;
        t1hVar.zzd |= 1;
    }

    public static void o(t1h t1hVar, long j) {
        t1hVar.zzd |= 2;
        t1hVar.zzf = j;
    }

    public static i1h p() {
        return (i1h) zzb.f();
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
                    return new acg(zzb);
                }
                return new ydg();
            }
            return new pmg(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
