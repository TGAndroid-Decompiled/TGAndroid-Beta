package defpackage;
public final class iuf extends v4g {
    private static final iuf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? v4gVar = new v4g();
        zzb = v4gVar;
        v4g.e(iuf.class, v4gVar);
    }

    public static guf l() {
        return (guf) zzb.j();
    }

    public static void m(iuf iufVar, int i) {
        iufVar.zzd |= 2;
        iufVar.zzf = i;
    }

    public static void n(iuf iufVar, int i) {
        iufVar.zzd |= 4;
        iufVar.zzg = i;
    }

    public static void o(iuf iufVar, boolean z) {
        iufVar.zzd |= 8;
        iufVar.zzh = z;
    }

    public static void p(iuf iufVar, int i) {
        iufVar.zze = i - 1;
        iufVar.zzd |= 1;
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
            return new s6g(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", bt7.w, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
