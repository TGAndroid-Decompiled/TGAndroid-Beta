package defpackage;
public final class njf extends buf {
    private static final njf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? bufVar = new buf();
        zzb = bufVar;
        buf.e(njf.class, bufVar);
    }

    public static mjf l() {
        return (mjf) zzb.j();
    }

    public static void m(njf njfVar, int i) {
        njfVar.zzd |= 2;
        njfVar.zzf = i;
    }

    public static void n(njf njfVar, int i) {
        njfVar.zzd |= 4;
        njfVar.zzg = i;
    }

    public static void o(njf njfVar, boolean z) {
        njfVar.zzd |= 8;
        njfVar.zzh = z;
    }

    public static void p(njf njfVar, int i) {
        njfVar.zze = i - 1;
        njfVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, buf bufVar) {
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
                    return new auf(zzb);
                }
                return new buf();
            }
            return new yvf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", bm2.x, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
