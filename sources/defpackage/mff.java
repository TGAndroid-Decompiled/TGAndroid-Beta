package defpackage;
public final class mff extends dqf {
    private static final mff zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        ?? dqfVar = new dqf();
        zzb = dqfVar;
        dqf.e(mff.class, dqfVar);
    }

    public static kff l() {
        return (kff) zzb.j();
    }

    public static void m(mff mffVar, int i) {
        mffVar.zzd |= 2;
        mffVar.zzf = i;
    }

    public static void n(mff mffVar, int i) {
        mffVar.zzd |= 4;
        mffVar.zzg = i;
    }

    public static void o(mff mffVar, int i) {
        mffVar.zzd |= 8;
        mffVar.zzh = i;
    }

    public static void p(mff mffVar, int i) {
        mffVar.zzd |= 16;
        mffVar.zzi = i;
    }

    public static void q(mff mffVar, int i) {
        mffVar.zze = i - 1;
        mffVar.zzd |= 1;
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
            return new asf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", kqf.y, "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
