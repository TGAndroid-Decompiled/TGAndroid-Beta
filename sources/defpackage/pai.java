package defpackage;
public final class pai extends pki {
    private static final pai zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        ?? pkiVar = new pki();
        zzb = pkiVar;
        pki.e(pai.class, pkiVar);
    }

    public static nai l() {
        return (nai) zzb.j();
    }

    public static void m(pai paiVar, int i) {
        paiVar.zzd |= 2;
        paiVar.zzf = i;
    }

    public static void n(pai paiVar, int i) {
        paiVar.zze = i - 1;
        paiVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, pki pkiVar) {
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
                    return new oki(zzb);
                }
                return new pki();
            }
            return new mmi(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", wki.y, "zzf"});
        }
        return (byte) 1;
    }
}
