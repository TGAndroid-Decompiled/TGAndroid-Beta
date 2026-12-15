package defpackage;
public final class akf extends buf {
    private static final akf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        ?? bufVar = new buf();
        zzb = bufVar;
        buf.e(akf.class, bufVar);
    }

    public static yjf l() {
        return (yjf) zzb.j();
    }

    public static void m(akf akfVar, int i) {
        akfVar.zzd |= 2;
        akfVar.zzf = i;
    }

    public static void n(akf akfVar, int i) {
        akfVar.zze = i - 1;
        akfVar.zzd |= 1;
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
            return new yvf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", ukf.y, "zzf"});
        }
        return (byte) 1;
    }
}
