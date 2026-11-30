package defpackage;
public final class nhf extends imf {
    private static final nhf zzb;
    private int zzd;
    private long zze;
    private long zzf;
    private qmf zzg = eof.d;

    static {
        nhf nhfVar = new nhf();
        zzb = nhfVar;
        imf.e(nhf.class, nhfVar);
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
                return new nhf();
            }
            return new fof(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", qhf.class});
        }
        return (byte) 1;
    }
}
