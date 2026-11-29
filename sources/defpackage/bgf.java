package defpackage;
public final class bgf extends umf {
    private static final bgf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        bgf bgfVar = new bgf();
        zzb = bgfVar;
        umf.e(bgf.class, bgfVar);
    }

    @Override
    public final Object h(int i, umf umfVar) {
        int i2 = i - 1;
        if (i2 != 0) {
            byte b = 1;
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            if (umfVar == null) {
                                b = 0;
                            }
                            this.zzh = b;
                            return null;
                        }
                        return zzb;
                    }
                    return new tmf(zzb);
                }
                return new bgf();
            }
            return new rof(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", jh5.s, "zzf", "zzg", bnf.F});
        }
        return Byte.valueOf(this.zzh);
    }
}
