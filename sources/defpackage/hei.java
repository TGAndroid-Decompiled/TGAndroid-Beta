package defpackage;
public final class hei extends pki {
    private static final hei zzb;
    private int zzd;
    private long zze;
    private vki zzf;
    private vki zzg;

    static {
        hei heiVar = new hei();
        zzb = heiVar;
        pki.e(hei.class, heiVar);
    }

    public hei() {
        tli tliVar = tli.d;
        this.zzf = tliVar;
        this.zzg = tliVar;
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
                return new hei();
            }
            return new mmi(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001စ\u0000\u0002\u0017\u0003\u0017", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
