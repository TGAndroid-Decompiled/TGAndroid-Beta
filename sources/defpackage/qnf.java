package defpackage;
public final class qnf extends isf {
    private static final qnf zzb;
    private int zzd;
    private String zze = "";
    private qsf zzf;
    private qsf zzg;
    private boolean zzh;

    static {
        qnf qnfVar = new qnf();
        zzb = qnfVar;
        isf.e(qnf.class, qnfVar);
    }

    public qnf() {
        euf eufVar = euf.d;
        this.zzf = eufVar;
        this.zzg = eufVar;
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
                return new qnf();
            }
            return new fuf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001", new Object[]{"zzd", "zze", "zzf", skf.class, "zzg", vjf.class, "zzh"});
        }
        return (byte) 1;
    }
}
