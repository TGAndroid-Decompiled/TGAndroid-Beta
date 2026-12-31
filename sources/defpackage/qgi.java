package defpackage;
public final class qgi extends asi {
    private static final qgi zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        qgi qgiVar = new qgi();
        zzb = qgiVar;
        asi.e(qgi.class, qgiVar);
    }

    public static ogi l() {
        return (ogi) zzb.j();
    }

    public static void m(qgi qgiVar, String str) {
        str.getClass();
        qgiVar.zzd |= 1;
        qgiVar.zze = str;
    }

    public static void n(qgi qgiVar, String str) {
        str.getClass();
        qgiVar.zzd |= 2;
        qgiVar.zzf = str;
    }

    @Override
    public final Object h(int i, asi asiVar) {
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
                    return new zri(zzb);
                }
                return new qgi();
            }
            return new xti(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
