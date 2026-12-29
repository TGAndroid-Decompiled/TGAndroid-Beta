package defpackage;
public final class mgi extends pki {
    private static final mgi zzb;
    private int zzd;
    private int zze;
    private xki zzf;
    private xki zzg;
    private int zzh;

    static {
        mgi mgiVar = new mgi();
        zzb = mgiVar;
        pki.e(mgi.class, mgiVar);
    }

    public mgi() {
        lmi lmiVar = lmi.d;
        this.zzf = lmiVar;
        this.zzg = lmiVar;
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
                return new mgi();
            }
            return new mmi(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001b\u0003\u001b\u0004င\u0001", new Object[]{"zzd", "zze", ll2.y, "zzf", rei.class, "zzg", rei.class, "zzh"});
        }
        return (byte) 1;
    }
}
