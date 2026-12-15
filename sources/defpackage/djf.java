package defpackage;
public final class djf extends puf {
    private static final djf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        djf djfVar = new djf();
        zzb = djfVar;
        puf.e(djf.class, djfVar);
    }

    public static ajf l() {
        return (ajf) zzb.j();
    }

    public static void m(djf djfVar, String str) {
        str.getClass();
        djfVar.zzd |= 1;
        djfVar.zze = str;
    }

    public static void n(djf djfVar, String str) {
        str.getClass();
        djfVar.zzd |= 2;
        djfVar.zzf = str;
    }

    @Override
    public final Object h(int i, puf pufVar) {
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
                    return new ouf(zzb);
                }
                return new djf();
            }
            return new mwf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
