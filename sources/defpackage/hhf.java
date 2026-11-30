package defpackage;
public final class hhf extends aof {
    private static final hhf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        hhf hhfVar = new hhf();
        zzb = hhfVar;
        aof.e(hhf.class, hhfVar);
    }

    @Override
    public final Object h(int i, aof aofVar) {
        int i2 = i - 1;
        if (i2 != 0) {
            byte b = 1;
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            if (aofVar == null) {
                                b = 0;
                            }
                            this.zzh = b;
                            return null;
                        }
                        return zzb;
                    }
                    return new znf(zzb);
                }
                return new hhf();
            }
            return new xpf(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", sh5.s, "zzf", "zzg", hof.F});
        }
        return Byte.valueOf(this.zzh);
    }
}
