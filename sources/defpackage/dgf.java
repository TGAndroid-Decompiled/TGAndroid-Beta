package defpackage;
public final class dgf extends dqf {
    private static final dgf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        ?? dqfVar = new dqf();
        zzb = dqfVar;
        dqf.e(dgf.class, dqfVar);
    }

    public static bgf l() {
        return (bgf) zzb.j();
    }

    public static void m(dgf dgfVar, int i) {
        dgfVar.zzd |= 2;
        dgfVar.zzf = i;
    }

    public static void n(dgf dgfVar, int i) {
        dgfVar.zze = i - 1;
        dgfVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, dqf dqfVar) {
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
                    return new cqf(zzb);
                }
                return new dqf();
            }
            return new asf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", xgf.y, "zzf"});
        }
        return (byte) 1;
    }
}
