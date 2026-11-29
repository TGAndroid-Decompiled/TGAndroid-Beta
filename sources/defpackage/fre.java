package defpackage;
public final class fre extends dae {
    private static final fre zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        fre freVar = new fre();
        zzb = freVar;
        dae.k(fre.class, freVar);
    }

    public static void n(fre freVar, String str) {
        freVar.zzd |= 8;
        freVar.zzh = str;
    }

    public static void o(fre freVar, String str) {
        str.getClass();
        freVar.zzd |= 2;
        freVar.zzf = str;
    }

    public static void p(fre freVar, int i) {
        freVar.zzd |= 16;
        freVar.zzi = i;
    }

    public static void q(fre freVar, int i) {
        freVar.zzg = yqb.e(i);
        freVar.zzd |= 4;
    }

    public static void r(fre freVar, int i) {
        freVar.zzd |= 1;
        freVar.zze = i;
    }

    public static mqe s() {
        return (mqe) zzb.f();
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
                    return new f8e(zzb);
                }
                return new fre();
            }
            return new vie(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", yyd.d, "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
