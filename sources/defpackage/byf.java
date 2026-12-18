package defpackage;
public final class byf extends v4g {
    private static final byf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        byf byfVar = new byf();
        zzb = byfVar;
        v4g.e(byf.class, byfVar);
    }

    @Override
    public final Object h(int i, v4g v4gVar) {
        int i2 = i - 1;
        if (i2 != 0) {
            byte b = 1;
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            if (v4gVar == null) {
                                b = 0;
                            }
                            this.zzh = b;
                            return null;
                        }
                        return zzb;
                    }
                    return new u4g(zzb);
                }
                return new byf();
            }
            return new s6g(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", ewe.r, "zzf", "zzg", uq5.y});
        }
        return Byte.valueOf(this.zzh);
    }
}
