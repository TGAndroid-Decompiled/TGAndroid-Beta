package defpackage;
public final class bgf extends imf {
    private static final bgf zzb;
    private int zzd;
    private long zze;
    private omf zzf;
    private omf zzg;

    static {
        bgf bgfVar = new bgf();
        zzb = bgfVar;
        imf.e(bgf.class, bgfVar);
    }

    public bgf() {
        mnf mnfVar = mnf.d;
        this.zzf = mnfVar;
        this.zzg = mnfVar;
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
                return new bgf();
            }
            return new fof(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001စ\u0000\u0002\u0017\u0003\u0017", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
