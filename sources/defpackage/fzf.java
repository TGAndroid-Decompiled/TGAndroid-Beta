package defpackage;
public final class fzf extends y5g {
    private static final fzf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        fzf fzfVar = new fzf();
        zzb = fzfVar;
        y5g.e(fzf.class, fzfVar);
    }

    @Override
    public final Object h(int i, y5g y5gVar) {
        int i2 = i - 1;
        if (i2 != 0) {
            byte b = 1;
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            if (y5gVar == null) {
                                b = 0;
                            }
                            this.zzh = b;
                            return null;
                        }
                        return zzb;
                    }
                    return new x5g(zzb);
                }
                return new fzf();
            }
            return new v7g(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", jxe.r, "zzf", "zzg", xr5.y});
        }
        return Byte.valueOf(this.zzh);
    }
}
