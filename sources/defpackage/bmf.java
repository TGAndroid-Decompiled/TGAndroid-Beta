package defpackage;
public final class bmf extends puf {
    private static final bmf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        bmf bmfVar = new bmf();
        zzb = bmfVar;
        puf.e(bmf.class, bmfVar);
    }

    public static zlf l() {
        return (zlf) zzb.j();
    }

    public static void m(bmf bmfVar, String str) {
        str.getClass();
        bmfVar.zzd |= 1;
        bmfVar.zze = str;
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
                return new bmf();
            }
            return new mwf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
