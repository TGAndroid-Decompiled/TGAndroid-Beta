package defpackage;
public final class tqe extends p9e {
    private static final tqe zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        tqe tqeVar = new tqe();
        zzb = tqeVar;
        p9e.k(tqe.class, tqeVar);
    }

    public static void n(tqe tqeVar, String str) {
        tqeVar.zzd |= 8;
        tqeVar.zzh = str;
    }

    public static void o(tqe tqeVar, String str) {
        str.getClass();
        tqeVar.zzd |= 2;
        tqeVar.zzf = str;
    }

    public static void p(tqe tqeVar, int i) {
        tqeVar.zzd |= 16;
        tqeVar.zzi = i;
    }

    public static void q(tqe tqeVar, int i) {
        tqeVar.zzg = mqb.e(i);
        tqeVar.zzd |= 4;
    }

    public static void r(tqe tqeVar, int i) {
        tqeVar.zzd |= 1;
        tqeVar.zze = i;
    }

    public static aqe s() {
        return (aqe) zzb.f();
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
                    return new r7e(zzb);
                }
                return new tqe();
            }
            return new iie(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", lyd.d, "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
