package defpackage;
public final class nte extends lce {
    private static final nte zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        nte nteVar = new nte();
        zzb = nteVar;
        lce.k(nte.class, nteVar);
    }

    public static void n(nte nteVar, String str) {
        nteVar.zzd |= 8;
        nteVar.zzh = str;
    }

    public static void o(nte nteVar, String str) {
        str.getClass();
        nteVar.zzd |= 2;
        nteVar.zzf = str;
    }

    public static void p(nte nteVar, int i) {
        nteVar.zzd |= 16;
        nteVar.zzi = i;
    }

    public static void q(nte nteVar, int i) {
        nteVar.zzg = nsb.e(i);
        nteVar.zzd |= 4;
    }

    public static void r(nte nteVar, int i) {
        nteVar.zzd |= 1;
        nteVar.zze = i;
    }

    public static use s() {
        return (use) zzb.f();
    }

    @Override
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            return zzb;
                        }
                        throw null;
                    }
                    return new nae(zzb);
                }
                return new nte();
            }
            return new dle(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", g1e.d, "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
