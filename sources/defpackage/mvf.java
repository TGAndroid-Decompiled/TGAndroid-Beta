package defpackage;
public final class mvf extends y5g {
    private static final mvf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? y5gVar = new y5g();
        zzb = y5gVar;
        y5g.e(mvf.class, y5gVar);
    }

    public static kvf l() {
        return (kvf) zzb.j();
    }

    public static void m(mvf mvfVar, int i) {
        mvfVar.zzd |= 2;
        mvfVar.zzf = i;
    }

    public static void n(mvf mvfVar, int i) {
        mvfVar.zzd |= 4;
        mvfVar.zzg = i;
    }

    public static void o(mvf mvfVar, boolean z) {
        mvfVar.zzd |= 8;
        mvfVar.zzh = z;
    }

    public static void p(mvf mvfVar, int i) {
        mvfVar.zze = i - 1;
        mvfVar.zzd |= 1;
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
            return new v7g(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", zt7.w, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
