package defpackage;
public final class pif extends buf {
    private static final pif zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        pif pifVar = new pif();
        zzb = pifVar;
        buf.e(pif.class, pifVar);
    }

    public static mif l() {
        return (mif) zzb.j();
    }

    public static void m(pif pifVar, String str) {
        str.getClass();
        pifVar.zzd |= 1;
        pifVar.zze = str;
    }

    public static void n(pif pifVar, String str) {
        str.getClass();
        pifVar.zzd |= 2;
        pifVar.zzf = str;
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
                return new pif();
            }
            return new yvf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
