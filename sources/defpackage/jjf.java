package defpackage;
public final class jjf extends cqf {
    private static final jjf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        jjf jjfVar = new jjf();
        zzb = jjfVar;
        cqf.e(jjf.class, jjfVar);
    }

    @Override
    public final Object h(int i, cqf cqfVar) {
        int i2 = i - 1;
        if (i2 != 0) {
            byte b = 1;
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            if (cqfVar == null) {
                                b = 0;
                            }
                            this.zzh = b;
                            return null;
                        }
                        return zzb;
                    }
                    return new bqf(zzb);
                }
                return new jjf();
            }
            return new zrf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", lj5.s, "zzf", "zzg", jqf.F});
        }
        return Byte.valueOf(this.zzh);
    }
}
