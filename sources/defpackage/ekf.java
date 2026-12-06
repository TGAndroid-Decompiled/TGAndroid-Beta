package defpackage;
public final class ekf extends xrf {
    private static final ekf zzb;
    private int zzd;
    private int zze;

    static {
        ?? xrfVar = new xrf();
        zzb = xrfVar;
        xrf.e(ekf.class, xrfVar);
    }

    @Override
    public final Object h(int i, xrf xrfVar) {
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
                    return new wrf(zzb);
                }
                return new xrf();
            }
            return new utf(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", lff.s});
        }
        return (byte) 1;
    }
}
