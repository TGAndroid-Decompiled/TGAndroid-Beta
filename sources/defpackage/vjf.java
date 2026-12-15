package defpackage;
public final class vjf extends buf {
    private static final vjf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        ?? bufVar = new buf();
        zzb = bufVar;
        buf.e(vjf.class, bufVar);
    }

    public static tjf l() {
        return (tjf) zzb.j();
    }

    public static void m(vjf vjfVar, int i) {
        vjfVar.zzd |= 2;
        vjfVar.zzf = i;
    }

    public static void n(vjf vjfVar, int i) {
        vjfVar.zzd |= 4;
        vjfVar.zzg = i;
    }

    public static void o(vjf vjfVar, int i) {
        vjfVar.zzd |= 8;
        vjfVar.zzh = i;
    }

    public static void p(vjf vjfVar, int i) {
        vjfVar.zze = i - 1;
        vjfVar.zzd |= 1;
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
            return new yvf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", xl5.x, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
