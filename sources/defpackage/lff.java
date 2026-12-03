package defpackage;
public final class lff extends cqf {
    private static final lff zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        ?? cqfVar = new cqf();
        zzb = cqfVar;
        cqf.e(lff.class, cqfVar);
    }

    public static jff l() {
        return (jff) zzb.j();
    }

    public static void m(lff lffVar, int i) {
        lffVar.zzd |= 2;
        lffVar.zzf = i;
    }

    public static void n(lff lffVar, int i) {
        lffVar.zzd |= 4;
        lffVar.zzg = i;
    }

    public static void o(lff lffVar, int i) {
        lffVar.zzd |= 8;
        lffVar.zzh = i;
    }

    public static void p(lff lffVar, int i) {
        lffVar.zzd |= 16;
        lffVar.zzi = i;
    }

    public static void q(lff lffVar, int i) {
        lffVar.zze = i - 1;
        lffVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, cqf cqfVar) {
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
                    return new bqf(zzb);
                }
                return new cqf();
            }
            return new zrf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", jqf.y, "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
