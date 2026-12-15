package defpackage;
public final class jkf extends puf {
    private static final jkf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        ?? pufVar = new puf();
        zzb = pufVar;
        puf.e(jkf.class, pufVar);
    }

    public static hkf l() {
        return (hkf) zzb.j();
    }

    public static void m(jkf jkfVar, int i) {
        jkfVar.zzd |= 2;
        jkfVar.zzf = i;
    }

    public static void n(jkf jkfVar, int i) {
        jkfVar.zzd |= 4;
        jkfVar.zzg = i;
    }

    public static void o(jkf jkfVar, int i) {
        jkfVar.zzd |= 8;
        jkfVar.zzh = i;
    }

    public static void p(jkf jkfVar, int i) {
        jkfVar.zze = i - 1;
        jkfVar.zzd |= 1;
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
            return new mwf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", cm5.x, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
