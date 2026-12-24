package defpackage;
public final class gnf extends xxf {
    private static final gnf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        ?? xxfVar = new xxf();
        zzb = xxfVar;
        xxf.e(gnf.class, xxfVar);
    }

    public static fnf l() {
        return (fnf) zzb.j();
    }

    public static void m(gnf gnfVar, int i) {
        gnfVar.zzd |= 2;
        gnfVar.zzf = i;
    }

    public static void n(gnf gnfVar, int i) {
        gnfVar.zzd |= 4;
        gnfVar.zzg = i;
    }

    public static void o(gnf gnfVar, int i) {
        gnfVar.zzd |= 8;
        gnfVar.zzh = i;
    }

    public static void p(gnf gnfVar, int i) {
        gnfVar.zzd |= 16;
        gnfVar.zzi = i;
    }

    public static void q(gnf gnfVar, int i) {
        gnfVar.zze = i - 1;
        gnfVar.zzd |= 1;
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
