package defpackage;
public final class amf extends dqf {
    private static final amf zzb;
    private int zzd;
    private int zze;
    private lqf zzf;
    private lqf zzg;
    private int zzh;

    static {
        amf amfVar = new amf();
        zzb = amfVar;
        dqf.e(amf.class, amfVar);
    }

    public amf() {
        zrf zrfVar = zrf.d;
        this.zzf = zrfVar;
        this.zzg = zrfVar;
    }

    @Override
    public final Object h(int i, dqf dqfVar) {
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
                    return new cqf(zzb);
                }
                return new amf();
            }
            return new asf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001b\u0003\u001b\u0004င\u0001", new Object[]{"zzd", "zze", mpf.x, "zzf", gkf.class, "zzg", gkf.class, "zzh"});
        }
        return (byte) 1;
    }
}
