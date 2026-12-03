package defpackage;
public final class phf extends cqf {
    private static final phf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        phf phfVar = new phf();
        zzb = phfVar;
        cqf.e(phf.class, phfVar);
    }

    public static nhf l() {
        return (nhf) zzb.j();
    }

    public static void m(phf phfVar, String str) {
        str.getClass();
        phfVar.zzd |= 1;
        phfVar.zze = str;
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
                return new phf();
            }
            return new zrf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
