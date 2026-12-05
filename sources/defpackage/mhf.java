package defpackage;
public final class mhf extends rrf {
    private static final mhf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        ?? rrfVar = new rrf();
        zzb = rrfVar;
        rrf.e(mhf.class, rrfVar);
    }

    public static khf l() {
        return (khf) zzb.j();
    }

    public static void m(mhf mhfVar, int i) {
        mhfVar.zzd |= 2;
        mhfVar.zzf = i;
    }

    public static void n(mhf mhfVar, int i) {
        mhfVar.zzd |= 4;
        mhfVar.zzg = i;
    }

    public static void o(mhf mhfVar, int i) {
        mhfVar.zzd |= 8;
        mhfVar.zzh = i;
    }

    public static void p(mhf mhfVar, int i) {
        mhfVar.zze = i - 1;
        mhfVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, rrf rrfVar) {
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
                    return new qrf(zzb);
                }
                return new rrf();
            }
            return new otf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", tj5.x, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
