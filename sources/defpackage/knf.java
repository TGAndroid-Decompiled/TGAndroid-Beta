package defpackage;
public final class knf extends xxf {
    private static final knf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? xxfVar = new xxf();
        zzb = xxfVar;
        xxf.e(knf.class, xxfVar);
    }

    public static inf l() {
        return (inf) zzb.j();
    }

    public static void m(knf knfVar, int i) {
        knfVar.zzd |= 2;
        knfVar.zzf = i;
    }

    public static void n(knf knfVar, int i) {
        knfVar.zzd |= 4;
        knfVar.zzg = i;
    }

    public static void o(knf knfVar, boolean z) {
        knfVar.zzd |= 8;
        knfVar.zzh = z;
    }

    public static void p(knf knfVar, int i) {
        knfVar.zze = i - 1;
        knfVar.zzd |= 1;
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
            return new uzf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", bm2.x, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
