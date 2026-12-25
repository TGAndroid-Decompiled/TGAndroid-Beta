package defpackage;
public final class uvf extends y5g {
    private static final uvf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        ?? y5gVar = new y5g();
        zzb = y5gVar;
        y5g.e(uvf.class, y5gVar);
    }

    public static svf l() {
        return (svf) zzb.j();
    }

    public static void m(uvf uvfVar, int i) {
        uvfVar.zzd |= 2;
        uvfVar.zzf = i;
    }

    public static void n(uvf uvfVar, int i) {
        uvfVar.zzd |= 4;
        uvfVar.zzg = i;
    }

    public static void o(uvf uvfVar, int i) {
        uvfVar.zzd |= 8;
        uvfVar.zzh = i;
    }

    public static void p(uvf uvfVar, int i) {
        uvfVar.zze = i - 1;
        uvfVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, y5g y5gVar) {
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
                    return new x5g(zzb);
                }
                return new y5g();
            }
            return new v7g(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", jxe.w, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
