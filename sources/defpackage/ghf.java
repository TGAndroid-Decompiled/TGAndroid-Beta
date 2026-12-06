package defpackage;
public final class ghf extends xrf {
    private static final ghf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        ?? xrfVar = new xrf();
        zzb = xrfVar;
        xrf.e(ghf.class, xrfVar);
    }

    public static fhf l() {
        return (fhf) zzb.j();
    }

    public static void m(ghf ghfVar, int i) {
        ghfVar.zzd |= 2;
        ghfVar.zzf = i;
    }

    public static void n(ghf ghfVar, int i) {
        ghfVar.zzd |= 4;
        ghfVar.zzg = i;
    }

    public static void o(ghf ghfVar, int i) {
        ghfVar.zzd |= 8;
        ghfVar.zzh = i;
    }

    public static void p(ghf ghfVar, int i) {
        ghfVar.zzd |= 16;
        ghfVar.zzi = i;
    }

    public static void q(ghf ghfVar, int i) {
        ghfVar.zze = i - 1;
        ghfVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, xrf xrfVar) {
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
                    return new wrf(zzb);
                }
                return new xrf();
            }
            return new utf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", esf.y, "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
