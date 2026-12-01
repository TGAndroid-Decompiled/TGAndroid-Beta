package defpackage;
public final class ote extends mce {
    private static final ote zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        ote oteVar = new ote();
        zzb = oteVar;
        mce.k(ote.class, oteVar);
    }

    public static void n(ote oteVar, String str) {
        oteVar.zzd |= 8;
        oteVar.zzh = str;
    }

    public static void o(ote oteVar, String str) {
        str.getClass();
        oteVar.zzd |= 2;
        oteVar.zzf = str;
    }

    public static void p(ote oteVar, int i) {
        oteVar.zzd |= 16;
        oteVar.zzi = i;
    }

    public static void q(ote oteVar, int i) {
        oteVar.zzg = psb.e(i);
        oteVar.zzd |= 4;
    }

    public static void r(ote oteVar, int i) {
        oteVar.zzd |= 1;
        oteVar.zze = i;
    }

    public static vse s() {
        return (vse) zzb.f();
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
                    return new oae(zzb);
                }
                return new ote();
            }
            return new ele(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", h1e.d, "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
