package defpackage;
public final class tnf extends nuf {
    private static final tnf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        tnf tnfVar = new tnf();
        zzb = tnfVar;
        nuf.e(tnf.class, tnfVar);
    }

    @Override
    public final Object h(int i, nuf nufVar) {
        int i2 = i - 1;
        if (i2 != 0) {
            byte b = 1;
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            if (nufVar == null) {
                                b = 0;
                            }
                            this.zzh = b;
                            return null;
                        }
                        return zzb;
                    }
                    return new muf(zzb);
                }
                return new tnf();
            }
            return new kwf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", am5.s, "zzf", "zzg", uuf.F});
        }
        return Byte.valueOf(this.zzh);
    }
}
