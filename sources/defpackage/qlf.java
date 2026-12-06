package defpackage;
public final class qlf extends xrf {
    private static final qlf zzb;
    private int zzd;
    private long zze;
    private dsf zzf;
    private dsf zzg;

    static {
        qlf qlfVar = new qlf();
        zzb = qlfVar;
        xrf.e(qlf.class, qlfVar);
    }

    public qlf() {
        btf btfVar = btf.d;
        this.zzf = btfVar;
        this.zzg = btfVar;
    }

    @Override
    public final Object h(int i, xrf xrfVar) {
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
                    return new wrf(zzb);
                }
                return new qlf();
            }
            return new utf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001စ\u0000\u0002\u0017\u0003\u0017", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
