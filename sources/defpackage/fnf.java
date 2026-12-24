package defpackage;
public final class fnf extends xxf {
    private static final fnf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        ?? xxfVar = new xxf();
        zzb = xxfVar;
        xxf.e(fnf.class, xxfVar);
    }

    public static enf l() {
        return (enf) zzb.j();
    }

    public static void m(fnf fnfVar, int i) {
        fnfVar.zzd |= 2;
        fnfVar.zzf = i;
    }

    public static void n(fnf fnfVar, int i) {
        fnfVar.zzd |= 4;
        fnfVar.zzg = i;
    }

    public static void o(fnf fnfVar, int i) {
        fnfVar.zzd |= 8;
        fnfVar.zzh = i;
    }

    public static void p(fnf fnfVar, int i) {
        fnfVar.zzd |= 16;
        fnfVar.zzi = i;
    }

    public static void q(fnf fnfVar, int i) {
        fnfVar.zze = i - 1;
        fnfVar.zzd |= 1;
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
            return new uzf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", eyf.y, "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
