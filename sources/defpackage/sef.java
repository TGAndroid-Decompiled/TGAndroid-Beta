package defpackage;
public final class sef extends dqf {
    private static final sef zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        sef sefVar = new sef();
        zzb = sefVar;
        dqf.e(sef.class, sefVar);
    }

    public static pef l() {
        return (pef) zzb.j();
    }

    public static void m(sef sefVar, String str) {
        str.getClass();
        sefVar.zzd |= 1;
        sefVar.zze = str;
    }

    public static void n(sef sefVar, String str) {
        str.getClass();
        sefVar.zzd |= 2;
        sefVar.zzf = str;
    }

    @Override
    public final Object h(int i, dqf dqfVar) {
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
                    return new cqf(zzb);
                }
                return new sef();
            }
            return new asf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
