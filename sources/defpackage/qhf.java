package defpackage;
public final class qhf extends imf {
    private static final qhf zzb;
    private int zzd;
    private String zze = "";
    private qmf zzf;
    private qmf zzg;
    private boolean zzh;

    static {
        qhf qhfVar = new qhf();
        zzb = qhfVar;
        imf.e(qhf.class, qhfVar);
    }

    public qhf() {
        eof eofVar = eof.d;
        this.zzf = eofVar;
        this.zzg = eofVar;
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
                return new qhf();
            }
            return new fof(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001", new Object[]{"zzd", "zze", "zzf", sef.class, "zzg", vdf.class, "zzh"});
        }
        return (byte) 1;
    }
}
