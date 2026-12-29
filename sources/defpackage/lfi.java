package defpackage;
public final class lfi extends pki {
    private static final lfi zzb;
    private int zzd;
    private xki zze;
    private xki zzf;
    private agi zzg;

    static {
        lfi lfiVar = new lfi();
        zzb = lfiVar;
        pki.e(lfi.class, lfiVar);
    }

    public lfi() {
        lmi lmiVar = lmi.d;
        this.zze = lmiVar;
        this.zzf = lmiVar;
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
                return new lfi();
            }
            return new mmi(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzd", "zze", jgi.class, "zzf", xbi.class, "zzg"});
        }
        return (byte) 1;
    }
}
