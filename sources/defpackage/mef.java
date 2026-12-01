package defpackage;
public final class mef extends zof {
    private static final mef zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? zofVar = new zof();
        zzb = zofVar;
        zof.e(mef.class, zofVar);
    }

    public static kef l() {
        return (kef) zzb.j();
    }

    public static void m(mef mefVar, int i) {
        mefVar.zzd |= 2;
        mefVar.zzf = i;
    }

    public static void n(mef mefVar, int i) {
        mefVar.zzd |= 4;
        mefVar.zzg = i;
    }

    public static void o(mef mefVar, boolean z) {
        mefVar.zzd |= 8;
        mefVar.zzh = z;
    }

    public static void p(mef mefVar, int i) {
        mefVar.zze = i - 1;
        mefVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, zof zofVar) {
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
                    return new yof(zzb);
                }
                return new zof();
            }
            return new wqf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", tk2.x, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
