package defpackage;
public final class ehf extends rrf {
    private static final ehf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? rrfVar = new rrf();
        zzb = rrfVar;
        rrf.e(ehf.class, rrfVar);
    }

    public static chf l() {
        return (chf) zzb.j();
    }

    public static void m(ehf ehfVar, int i) {
        ehfVar.zzd |= 2;
        ehfVar.zzf = i;
    }

    public static void n(ehf ehfVar, int i) {
        ehfVar.zzd |= 4;
        ehfVar.zzg = i;
    }

    public static void o(ehf ehfVar, boolean z) {
        ehfVar.zzd |= 8;
        ehfVar.zzh = z;
    }

    public static void p(ehf ehfVar, int i) {
        ehfVar.zze = i - 1;
        ehfVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, rrf rrfVar) {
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
                    return new qrf(zzb);
                }
                return new rrf();
            }
            return new otf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", gl2.x, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
