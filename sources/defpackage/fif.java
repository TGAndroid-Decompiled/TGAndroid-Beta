package defpackage;
public final class fif extends imf {
    private static final fif zzb;
    private int zzd;
    private int zze;
    private qmf zzf;
    private qmf zzg;
    private int zzh;

    static {
        fif fifVar = new fif();
        zzb = fifVar;
        imf.e(fif.class, fifVar);
    }

    public fif() {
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
                return new fif();
            }
            return new fof(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001b\u0003\u001b\u0004င\u0001", new Object[]{"zzd", "zze", rlf.x, "zzf", lgf.class, "zzg", lgf.class, "zzh"});
        }
        return (byte) 1;
    }
}
