package defpackage;
public final class euf extends v4g {
    private static final euf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        ?? v4gVar = new v4g();
        zzb = v4gVar;
        v4g.e(euf.class, v4gVar);
    }

    public static cuf l() {
        return (cuf) zzb.j();
    }

    public static void m(euf eufVar, int i) {
        eufVar.zzd |= 2;
        eufVar.zzf = i;
    }

    public static void n(euf eufVar, int i) {
        eufVar.zzd |= 4;
        eufVar.zzg = i;
    }

    public static void o(euf eufVar, int i) {
        eufVar.zzd |= 8;
        eufVar.zzh = i;
    }

    public static void p(euf eufVar, int i) {
        eufVar.zzd |= 16;
        eufVar.zzi = i;
    }

    public static void q(euf eufVar, int i) {
        eufVar.zze = i - 1;
        eufVar.zzd |= 1;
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
            return new s6g(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", uq5.w, "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
