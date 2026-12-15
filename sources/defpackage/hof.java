package defpackage;
public final class hof extends puf {
    private static final hof zzb;
    private int zzd;
    private long zze;
    private vuf zzf;
    private vuf zzg;

    static {
        hof hofVar = new hof();
        zzb = hofVar;
        puf.e(hof.class, hofVar);
    }

    public hof() {
        tvf tvfVar = tvf.d;
        this.zzf = tvfVar;
        this.zzg = tvfVar;
    }

    @Override
    public final Object h(int i, puf pufVar) {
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
                    return new ouf(zzb);
                }
                return new hof();
            }
            return new mwf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001စ\u0000\u0002\u0017\u0003\u0017", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
