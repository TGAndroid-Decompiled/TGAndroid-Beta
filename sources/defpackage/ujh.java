package defpackage;
public final class ujh extends oqh {
    private static final ujh zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        ujh ujhVar = new ujh();
        zzb = ujhVar;
        oqh.e(ujh.class, ujhVar);
    }

    @Override
    public final Object h(int i, oqh oqhVar) {
        int i2 = i - 1;
        if (i2 != 0) {
            byte b = 1;
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            if (oqhVar == null) {
                                b = 0;
                            }
                            this.zzh = b;
                            return null;
                        }
                        return zzb;
                    }
                    return new nqh(zzb);
                }
                return new ujh();
            }
            return new lsh(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", yhg.r, "zzf", "zzg", sr5.y});
        }
        return Byte.valueOf(this.zzh);
    }
}
