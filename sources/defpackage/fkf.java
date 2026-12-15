package defpackage;
public final class fkf extends luf {
    private static final fkf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        ?? lufVar = new luf();
        zzb = lufVar;
        luf.e(fkf.class, lufVar);
    }

    public static dkf l() {
        return (dkf) zzb.j();
    }

    public static void m(fkf fkfVar, int i) {
        fkfVar.zzd |= 2;
        fkfVar.zzf = i;
    }

    public static void n(fkf fkfVar, int i) {
        fkfVar.zzd |= 4;
        fkfVar.zzg = i;
    }

    public static void o(fkf fkfVar, int i) {
        fkfVar.zzd |= 8;
        fkfVar.zzh = i;
    }

    public static void p(fkf fkfVar, int i) {
        fkfVar.zze = i - 1;
        fkfVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, luf lufVar) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return null;
                        }
                        return zzb;
                    }
                    return new kuf(zzb);
                }
                return new luf();
            }
            return new iwf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", zl5.x, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
