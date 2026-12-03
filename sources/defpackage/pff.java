package defpackage;
public final class pff extends cqf {
    private static final pff zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? cqfVar = new cqf();
        zzb = cqfVar;
        cqf.e(pff.class, cqfVar);
    }

    public static nff l() {
        return (nff) zzb.j();
    }

    public static void m(pff pffVar, int i) {
        pffVar.zzd |= 2;
        pffVar.zzf = i;
    }

    public static void n(pff pffVar, int i) {
        pffVar.zzd |= 4;
        pffVar.zzg = i;
    }

    public static void o(pff pffVar, boolean z) {
        pffVar.zzd |= 8;
        pffVar.zzh = z;
    }

    public static void p(pff pffVar, int i) {
        pffVar.zze = i - 1;
        pffVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, cqf cqfVar) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return null;
                        }
                        return zzb;
                    }
                    return new bqf(zzb);
                }
                return new cqf();
            }
            return new zrf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", hl2.x, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
