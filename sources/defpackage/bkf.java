package defpackage;
public final class bkf extends puf {
    private static final bkf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? pufVar = new puf();
        zzb = pufVar;
        puf.e(bkf.class, pufVar);
    }

    public static akf l() {
        return (akf) zzb.j();
    }

    public static void m(bkf bkfVar, int i) {
        bkfVar.zzd |= 2;
        bkfVar.zzf = i;
    }

    public static void n(bkf bkfVar, int i) {
        bkfVar.zzd |= 4;
        bkfVar.zzg = i;
    }

    public static void o(bkf bkfVar, boolean z) {
        bkfVar.zzd |= 8;
        bkfVar.zzh = z;
    }

    public static void p(bkf bkfVar, int i) {
        bkfVar.zze = i - 1;
        bkfVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, puf pufVar) {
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
                    return new ouf(zzb);
                }
                return new puf();
            }
            return new mwf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", bm2.x, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
