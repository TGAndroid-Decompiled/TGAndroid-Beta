package defpackage;
public final class ili extends asi {
    private static final ili zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        ili iliVar = new ili();
        zzb = iliVar;
        asi.e(ili.class, iliVar);
    }

    @Override
    public final Object h(int i, asi asiVar) {
        int i2 = i - 1;
        if (i2 != 0) {
            byte b = 1;
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            if (asiVar == null) {
                                b = 0;
                            }
                            this.zzh = b;
                            return null;
                        }
                        return zzb;
                    }
                    return new zri(zzb);
                }
                return new ili();
            }
            return new xti(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", ojh.s, "zzf", "zzg", bj5.H});
        }
        return Byte.valueOf(this.zzh);
    }
}
