package defpackage;
public final class snf extends xxf {
    private static final snf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        ?? xxfVar = new xxf();
        zzb = xxfVar;
        xxf.e(snf.class, xxfVar);
    }

    public static qnf l() {
        return (qnf) zzb.j();
    }

    public static void m(snf snfVar, int i) {
        snfVar.zzd |= 2;
        snfVar.zzf = i;
    }

    public static void n(snf snfVar, int i) {
        snfVar.zzd |= 4;
        snfVar.zzg = i;
    }

    public static void o(snf snfVar, int i) {
        snfVar.zzd |= 8;
        snfVar.zzh = i;
    }

    public static void p(snf snfVar, int i) {
        snfVar.zze = i - 1;
        snfVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, xxf xxfVar) {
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
                    return new wxf(zzb);
                }
                return new xxf();
            }
            return new uzf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", nm5.x, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
