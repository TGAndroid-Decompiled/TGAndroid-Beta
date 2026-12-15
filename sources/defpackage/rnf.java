package defpackage;
public final class rnf extends luf {
    private static final rnf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        rnf rnfVar = new rnf();
        zzb = rnfVar;
        luf.e(rnf.class, rnfVar);
    }

    @Override
    public final Object h(int i, luf lufVar) {
        int i2 = i - 1;
        if (i2 != 0) {
            byte b = 1;
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            if (lufVar == null) {
                                b = 0;
                            }
                            this.zzh = b;
                            return null;
                        }
                        return zzb;
                    }
                    return new kuf(zzb);
                }
                return new rnf();
            }
            return new iwf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", zl5.s, "zzf", "zzg", suf.F});
        }
        return Byte.valueOf(this.zzh);
    }
}
