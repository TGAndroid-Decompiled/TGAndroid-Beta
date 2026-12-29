package defpackage;
public final class cci extends pki {
    private static final cci zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        cci cciVar = new cci();
        zzb = cciVar;
        pki.e(cci.class, cciVar);
    }

    public static aci l() {
        return (aci) zzb.j();
    }

    public static void m(cci cciVar, String str) {
        str.getClass();
        cciVar.zzd |= 1;
        cciVar.zze = str;
    }

    @Override
    public final Object h(int i, pki pkiVar) {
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
                    return new oki(zzb);
                }
                return new cci();
            }
            return new mmi(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
