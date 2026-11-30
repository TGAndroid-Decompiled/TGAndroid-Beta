package defpackage;
public final class ehf extends imf {
    private static final ehf zzb;
    private int zzd;
    private qmf zze;
    private qmf zzf;
    private thf zzg;

    static {
        ehf ehfVar = new ehf();
        zzb = ehfVar;
        imf.e(ehf.class, ehfVar);
    }

    public ehf() {
        eof eofVar = eof.d;
        this.zze = eofVar;
        this.zzf = eofVar;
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
                return new ehf();
            }
            return new fof(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003ဉ\u0000", new Object[]{"zzd", "zze", cif.class, "zzf", qdf.class, "zzg"});
        }
        return (byte) 1;
    }
}
