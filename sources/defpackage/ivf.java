package defpackage;
public final class ivf extends y5g {
    private static final ivf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        ?? y5gVar = new y5g();
        zzb = y5gVar;
        y5g.e(ivf.class, y5gVar);
    }

    public static gvf l() {
        return (gvf) zzb.j();
    }

    public static void m(ivf ivfVar, int i) {
        ivfVar.zzd |= 2;
        ivfVar.zzf = i;
    }

    public static void n(ivf ivfVar, int i) {
        ivfVar.zzd |= 4;
        ivfVar.zzg = i;
    }

    public static void o(ivf ivfVar, int i) {
        ivfVar.zzd |= 8;
        ivfVar.zzh = i;
    }

    public static void p(ivf ivfVar, int i) {
        ivfVar.zzd |= 16;
        ivfVar.zzi = i;
    }

    public static void q(ivf ivfVar, int i) {
        ivfVar.zze = i - 1;
        ivfVar.zzd |= 1;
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
            return new v7g(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", xr5.w, "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
