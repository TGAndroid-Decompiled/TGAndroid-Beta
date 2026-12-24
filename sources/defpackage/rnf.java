package defpackage;
public final class rnf extends xxf {
    private static final rnf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        ?? xxfVar = new xxf();
        zzb = xxfVar;
        xxf.e(rnf.class, xxfVar);
    }

    public static pnf l() {
        return (pnf) zzb.j();
    }

    public static void m(rnf rnfVar, int i) {
        rnfVar.zzd |= 2;
        rnfVar.zzf = i;
    }

    public static void n(rnf rnfVar, int i) {
        rnfVar.zzd |= 4;
        rnfVar.zzg = i;
    }

    public static void o(rnf rnfVar, int i) {
        rnfVar.zzd |= 8;
        rnfVar.zzh = i;
    }

    public static void p(rnf rnfVar, int i) {
        rnfVar.zze = i - 1;
        rnfVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, xxf xxfVar) {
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
                    return new wxf(zzb);
                }
                return new xxf();
            }
            return new uzf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", nm5.x, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
