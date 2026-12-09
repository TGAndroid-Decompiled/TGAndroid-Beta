package defpackage;
public final class fhf extends qsf {
    private static final fhf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        fhf fhfVar = new fhf();
        zzb = fhfVar;
        qsf.e(fhf.class, fhfVar);
    }

    public static chf l() {
        return (chf) zzb.j();
    }

    public static void m(fhf fhfVar, String str) {
        str.getClass();
        fhfVar.zzd |= 1;
        fhfVar.zze = str;
    }

    public static void n(fhf fhfVar, String str) {
        str.getClass();
        fhfVar.zzd |= 2;
        fhfVar.zzf = str;
    }

    @Override
    public final Object h(int i, qsf qsfVar) {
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
                    return new psf(zzb);
                }
                return new fhf();
            }
            return new nuf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
