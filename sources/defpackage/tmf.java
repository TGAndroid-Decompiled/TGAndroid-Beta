package defpackage;
public final class tmf extends xrf {
    private static final tmf zzb;
    private int zzd;
    private fsf zze;
    private fsf zzf;
    private inf zzg;

    static {
        tmf tmfVar = new tmf();
        zzb = tmfVar;
        xrf.e(tmf.class, tmfVar);
    }

    public tmf() {
        ttf ttfVar = ttf.d;
        this.zze = ttfVar;
        this.zzf = ttfVar;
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
                return new tmf();
            }
            return new utf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzd", "zze", rnf.class, "zzf", fjf.class, "zzg"});
        }
        return (byte) 1;
    }
}
