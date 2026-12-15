package defpackage;
public final class okf extends puf {
    private static final okf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        ?? pufVar = new puf();
        zzb = pufVar;
        puf.e(okf.class, pufVar);
    }

    public static mkf l() {
        return (mkf) zzb.j();
    }

    public static void m(okf okfVar, int i) {
        okfVar.zzd |= 2;
        okfVar.zzf = i;
    }

    public static void n(okf okfVar, int i) {
        okfVar.zze = i - 1;
        okfVar.zzd |= 1;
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
            return new mwf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", ilf.y, "zzf"});
        }
        return (byte) 1;
    }
}
