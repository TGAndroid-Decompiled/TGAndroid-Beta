package defpackage;
public final class quf extends v4g {
    private static final quf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        ?? v4gVar = new v4g();
        zzb = v4gVar;
        v4g.e(quf.class, v4gVar);
    }

    public static ouf l() {
        return (ouf) zzb.j();
    }

    public static void m(quf qufVar, int i) {
        qufVar.zzd |= 2;
        qufVar.zzf = i;
    }

    public static void n(quf qufVar, int i) {
        qufVar.zzd |= 4;
        qufVar.zzg = i;
    }

    public static void o(quf qufVar, int i) {
        qufVar.zzd |= 8;
        qufVar.zzh = i;
    }

    public static void p(quf qufVar, int i) {
        qufVar.zze = i - 1;
        qufVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, v4g v4gVar) {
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
                    return new u4g(zzb);
                }
                return new v4g();
            }
            return new s6g(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", ewe.w, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
