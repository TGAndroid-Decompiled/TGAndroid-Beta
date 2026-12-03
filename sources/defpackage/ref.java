package defpackage;
public final class ref extends cqf {
    private static final ref zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        ref refVar = new ref();
        zzb = refVar;
        cqf.e(ref.class, refVar);
    }

    public static oef l() {
        return (oef) zzb.j();
    }

    public static void m(ref refVar, String str) {
        str.getClass();
        refVar.zzd |= 1;
        refVar.zze = str;
    }

    public static void n(ref refVar, String str) {
        str.getClass();
        refVar.zzd |= 2;
        refVar.zzf = str;
    }

    @Override
    public final Object h(int i, cqf cqfVar) {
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
                    return new bqf(zzb);
                }
                return new ref();
            }
            return new zrf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
