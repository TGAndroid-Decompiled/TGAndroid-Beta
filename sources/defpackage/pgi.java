package defpackage;
public final class pgi extends pki {
    private static final pgi zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private xki zzg;
    private xki zzh;
    private int zzi;

    static {
        pgi pgiVar = new pgi();
        zzb = pgiVar;
        pki.e(pgi.class, pgiVar);
    }

    public pgi() {
        lmi lmiVar = lmi.d;
        this.zzg = lmiVar;
        this.zzh = lmiVar;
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
                return new pgi();
            }
            return new mmi(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003\u001b\u0004\u001b\u0005᠌\u0002", new Object[]{"zzd", "zze", lo7.x, "zzf", ach.x, "zzg", cci.class, "zzh", cci.class, "zzi", lo7.n});
        }
        return (byte) 1;
    }
}
