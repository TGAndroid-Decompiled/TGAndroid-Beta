package defpackage;
public final class hof extends qsf {
    private static final hof zzb;
    private int zzd;
    private String zze = "";

    static {
        hof hofVar = new hof();
        zzb = hofVar;
        qsf.e(hof.class, hofVar);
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
                return new hof();
            }
            return new nuf(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        return (byte) 1;
    }
}
