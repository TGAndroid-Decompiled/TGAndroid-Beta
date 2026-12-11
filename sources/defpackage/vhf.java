package defpackage;
public final class vhf extends isf {
    private static final vhf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? isfVar = new isf();
        zzb = isfVar;
        isf.e(vhf.class, isfVar);
    }

    public static thf l() {
        return (thf) zzb.j();
    }

    public static void m(vhf vhfVar, int i) {
        vhfVar.zzd |= 2;
        vhfVar.zzf = i;
    }

    public static void n(vhf vhfVar, int i) {
        vhfVar.zzd |= 4;
        vhfVar.zzg = i;
    }

    public static void o(vhf vhfVar, boolean z) {
        vhfVar.zzd |= 8;
        vhfVar.zzh = z;
    }

    public static void p(vhf vhfVar, int i) {
        vhfVar.zze = i - 1;
        vhfVar.zzd |= 1;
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
            return new fuf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", pl2.x, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
