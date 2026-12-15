package defpackage;
public final class hnf extends buf {
    private static final hnf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        hnf hnfVar = new hnf();
        zzb = hnfVar;
        buf.e(hnf.class, hnfVar);
    }

    @Override
    public final Object h(int i, buf bufVar) {
        int i2 = i - 1;
        if (i2 != 0) {
            byte b = 1;
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            if (bufVar == null) {
                                b = 0;
                            }
                            this.zzh = b;
                            return null;
                        }
                        return zzb;
                    }
                    return new auf(zzb);
                }
                return new hnf();
            }
            return new yvf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", xl5.s, "zzf", "zzg", iuf.F});
        }
        return Byte.valueOf(this.zzh);
    }
}
