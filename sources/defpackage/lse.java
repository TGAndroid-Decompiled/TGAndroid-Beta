package defpackage;
public final class lse extends jbe {
    private static final lse zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        lse lseVar = new lse();
        zzb = lseVar;
        jbe.k(lse.class, lseVar);
    }

    public static void n(lse lseVar, String str) {
        lseVar.zzd |= 8;
        lseVar.zzh = str;
    }

    public static void o(lse lseVar, String str) {
        str.getClass();
        lseVar.zzd |= 2;
        lseVar.zzf = str;
    }

    public static void p(lse lseVar, int i) {
        lseVar.zzd |= 16;
        lseVar.zzi = i;
    }

    public static void q(lse lseVar, int i) {
        lseVar.zzg = irb.e(i);
        lseVar.zzd |= 4;
    }

    public static void r(lse lseVar, int i) {
        lseVar.zzd |= 1;
        lseVar.zze = i;
    }

    public static sre s() {
        return (sre) zzb.f();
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
                    return new l9e(zzb);
                }
                return new lse();
            }
            return new bke(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", e0e.d, "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
