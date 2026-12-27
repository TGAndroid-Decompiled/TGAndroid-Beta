package defpackage;
public final class cfh extends oqh {
    private static final cfh zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        cfh cfhVar = new cfh();
        zzb = cfhVar;
        oqh.e(cfh.class, cfhVar);
    }

    public static zeh l() {
        return (zeh) zzb.j();
    }

    public static void m(cfh cfhVar, String str) {
        str.getClass();
        cfhVar.zzd |= 1;
        cfhVar.zze = str;
    }

    public static void n(cfh cfhVar, String str) {
        str.getClass();
        cfhVar.zzd |= 2;
        cfhVar.zzf = str;
    }

    @Override
    public final Object h(int i, oqh oqhVar) {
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
                    return new nqh(zzb);
                }
                return new cfh();
            }
            return new lsh(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
