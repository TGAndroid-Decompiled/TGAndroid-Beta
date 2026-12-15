package defpackage;
public final class nlf extends buf {
    private static final nlf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        nlf nlfVar = new nlf();
        zzb = nlfVar;
        buf.e(nlf.class, nlfVar);
    }

    public static llf l() {
        return (llf) zzb.j();
    }

    public static void m(nlf nlfVar, String str) {
        str.getClass();
        nlfVar.zzd |= 1;
        nlfVar.zze = str;
    }

    @Override
    public final Object h(int i, buf bufVar) {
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
                    return new auf(zzb);
                }
                return new nlf();
            }
            return new yvf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
