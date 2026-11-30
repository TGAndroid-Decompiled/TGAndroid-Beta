package defpackage;
public final class vdf extends imf {
    private static final vdf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        vdf vdfVar = new vdf();
        zzb = vdfVar;
        imf.e(vdf.class, vdfVar);
    }

    public static tdf l() {
        return (tdf) zzb.j();
    }

    public static void m(vdf vdfVar, String str) {
        str.getClass();
        vdfVar.zzd |= 1;
        vdfVar.zze = str;
    }

    @Override
    public final Object h(int i, imf imfVar) {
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
                    return new hmf(zzb);
                }
                return new vdf();
            }
            return new fof(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
