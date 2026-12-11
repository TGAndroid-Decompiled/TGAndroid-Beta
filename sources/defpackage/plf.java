package defpackage;
public final class plf extends isf {
    private static final plf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        plf plfVar = new plf();
        zzb = plfVar;
        isf.e(plf.class, plfVar);
    }

    @Override
    public final Object h(int i, isf isfVar) {
        int i2 = i - 1;
        if (i2 != 0) {
            byte b = 1;
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            if (isfVar == null) {
                                b = 0;
                            }
                            this.zzh = b;
                            return null;
                        }
                        return zzb;
                    }
                    return new hsf(zzb);
                }
                return new plf();
            }
            return new fuf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", cl5.s, "zzf", "zzg", psf.F});
        }
        return Byte.valueOf(this.zzh);
    }
}
