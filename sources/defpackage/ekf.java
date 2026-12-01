package defpackage;
public final class ekf extends zof {
    private static final ekf zzb;
    private int zzd;
    private long zze;
    private long zzf;
    private hpf zzg = vqf.d;

    static {
        ekf ekfVar = new ekf();
        zzb = ekfVar;
        zof.e(ekf.class, ekfVar);
    }

    @Override
    public final Object h(int i, zof zofVar) {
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
                    return new yof(zzb);
                }
                return new ekf();
            }
            return new wqf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", hkf.class});
        }
        return (byte) 1;
    }
}
