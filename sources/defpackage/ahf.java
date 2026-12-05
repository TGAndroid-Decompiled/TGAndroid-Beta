package defpackage;
public final class ahf extends rrf {
    private static final ahf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        ?? rrfVar = new rrf();
        zzb = rrfVar;
        rrf.e(ahf.class, rrfVar);
    }

    public static zgf l() {
        return (zgf) zzb.j();
    }

    public static void m(ahf ahfVar, int i) {
        ahfVar.zzd |= 2;
        ahfVar.zzf = i;
    }

    public static void n(ahf ahfVar, int i) {
        ahfVar.zzd |= 4;
        ahfVar.zzg = i;
    }

    public static void o(ahf ahfVar, int i) {
        ahfVar.zzd |= 8;
        ahfVar.zzh = i;
    }

    public static void p(ahf ahfVar, int i) {
        ahfVar.zzd |= 16;
        ahfVar.zzi = i;
    }

    public static void q(ahf ahfVar, int i) {
        ahfVar.zze = i - 1;
        ahfVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, rrf rrfVar) {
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
                    return new qrf(zzb);
                }
                return new rrf();
            }
            return new otf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", yrf.y, "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
