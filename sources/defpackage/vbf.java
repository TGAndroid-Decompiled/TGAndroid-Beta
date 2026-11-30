package defpackage;
public final class vbf extends imf {
    private static final vbf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? imfVar = new imf();
        zzb = imfVar;
        imf.e(vbf.class, imfVar);
    }

    public static tbf l() {
        return (tbf) zzb.j();
    }

    public static void m(vbf vbfVar, int i) {
        vbfVar.zzd |= 2;
        vbfVar.zzf = i;
    }

    public static void n(vbf vbfVar, int i) {
        vbfVar.zzd |= 4;
        vbfVar.zzg = i;
    }

    public static void o(vbf vbfVar, boolean z) {
        vbfVar.zzd |= 8;
        vbfVar.zzh = z;
    }

    public static void p(vbf vbfVar, int i) {
        vbfVar.zze = i - 1;
        vbfVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, imf imfVar) {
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
                    return new hmf(zzb);
                }
                return new imf();
            }
            return new fof(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", zj2.x, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
