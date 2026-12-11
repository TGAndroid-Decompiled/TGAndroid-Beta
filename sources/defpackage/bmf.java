package defpackage;
public final class bmf extends isf {
    private static final bmf zzb;
    private int zzd;
    private long zze;
    private osf zzf;
    private osf zzg;

    static {
        bmf bmfVar = new bmf();
        zzb = bmfVar;
        isf.e(bmf.class, bmfVar);
    }

    public bmf() {
        mtf mtfVar = mtf.d;
        this.zzf = mtfVar;
        this.zzg = mtfVar;
    }

    @Override
    public final Object h(int i, isf isfVar) {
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
                    return new hsf(zzb);
                }
                return new bmf();
            }
            return new fuf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001စ\u0000\u0002\u0017\u0003\u0017", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
