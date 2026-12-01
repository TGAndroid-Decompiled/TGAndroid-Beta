package defpackage;
public final class qef extends dpf {
    private static final qef zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? dpfVar = new dpf();
        zzb = dpfVar;
        dpf.e(qef.class, dpfVar);
    }

    public static oef l() {
        return (oef) zzb.j();
    }

    public static void m(qef qefVar, int i) {
        qefVar.zzd |= 2;
        qefVar.zzf = i;
    }

    public static void n(qef qefVar, int i) {
        qefVar.zzd |= 4;
        qefVar.zzg = i;
    }

    public static void o(qef qefVar, boolean z) {
        qefVar.zzd |= 8;
        qefVar.zzh = z;
    }

    public static void p(qef qefVar, int i) {
        qefVar.zze = i - 1;
        qefVar.zzd |= 1;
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
            return new arf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", tk2.x, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
