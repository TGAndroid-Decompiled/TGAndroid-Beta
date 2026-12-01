package defpackage;
public final class mef extends dpf {
    private static final mef zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        ?? dpfVar = new dpf();
        zzb = dpfVar;
        dpf.e(mef.class, dpfVar);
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

    public static void o(mef mefVar, int i) {
        mefVar.zzd |= 8;
        mefVar.zzh = i;
    }

    public static void p(mef mefVar, int i) {
        mefVar.zzd |= 16;
        mefVar.zzi = i;
    }

    public static void q(mef mefVar, int i) {
        mefVar.zze = i - 1;
        mefVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, dpf dpfVar) {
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
                    return new cpf(zzb);
                }
                return new dpf();
            }
            return new arf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", kpf.y, "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
