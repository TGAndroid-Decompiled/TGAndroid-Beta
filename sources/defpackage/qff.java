package defpackage;
public final class qff extends dqf {
    private static final qff zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? dqfVar = new dqf();
        zzb = dqfVar;
        dqf.e(qff.class, dqfVar);
    }

    public static off l() {
        return (off) zzb.j();
    }

    public static void m(qff qffVar, int i) {
        qffVar.zzd |= 2;
        qffVar.zzf = i;
    }

    public static void n(qff qffVar, int i) {
        qffVar.zzd |= 4;
        qffVar.zzg = i;
    }

    public static void o(qff qffVar, boolean z) {
        qffVar.zzd |= 8;
        qffVar.zzh = z;
    }

    public static void p(qff qffVar, int i) {
        qffVar.zze = i - 1;
        qffVar.zzd |= 1;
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
            return new asf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", gl2.x, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
