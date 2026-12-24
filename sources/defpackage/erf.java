package defpackage;
public final class erf extends xxf {
    private static final erf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        erf erfVar = new erf();
        zzb = erfVar;
        xxf.e(erf.class, erfVar);
    }

    @Override
    public final Object h(int i, xxf xxfVar) {
        int i2 = i - 1;
        if (i2 != 0) {
            byte b = 1;
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            if (xxfVar == null) {
                                b = 0;
                            }
                            this.zzh = b;
                            return null;
                        }
                        return zzb;
                    }
                    return new wxf(zzb);
                }
                return new erf();
            }
            return new uzf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", nm5.s, "zzf", "zzg", eyf.F});
        }
        return Byte.valueOf(this.zzh);
    }
}
