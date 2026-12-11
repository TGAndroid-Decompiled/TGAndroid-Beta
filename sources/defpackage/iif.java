package defpackage;
public final class iif extends isf {
    private static final iif zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        ?? isfVar = new isf();
        zzb = isfVar;
        isf.e(iif.class, isfVar);
    }

    public static gif l() {
        return (gif) zzb.j();
    }

    public static void m(iif iifVar, int i) {
        iifVar.zzd |= 2;
        iifVar.zzf = i;
    }

    public static void n(iif iifVar, int i) {
        iifVar.zze = i - 1;
        iifVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, isf isfVar) {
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
                    return new hsf(zzb);
                }
                return new isf();
            }
            return new fuf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", cjf.y, "zzf"});
        }
        return (byte) 1;
    }
}
