package defpackage;
public final class vef extends dse {
    private static final vef zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private mbf zzg;
    private ybf zzh;

    static {
        vef vefVar = new vef();
        zzb = vefVar;
        dse.k(vef.class, vefVar);
    }

    public static void n(vef vefVar, g7f g7fVar) {
        vefVar.zzf = g7fVar;
        vefVar.zze = 2;
    }

    public static void o(vef vefVar, g8f g8fVar) {
        vefVar.zzf = g8fVar;
        vefVar.zze = 3;
    }

    public static void p(vef vefVar, w9f w9fVar) {
        w9fVar.getClass();
        vefVar.zzf = w9fVar;
        vefVar.zze = 7;
    }

    public static void q(vef vefVar, mbf mbfVar) {
        mbfVar.getClass();
        vefVar.zzg = mbfVar;
        vefVar.zzd |= 1;
    }

    public static void r(vef vefVar, agf agfVar) {
        vefVar.zzf = agfVar;
        vefVar.zze = 8;
    }

    public static void s(vef vefVar, pgf pgfVar) {
        vefVar.zzf = pgfVar;
        vefVar.zze = 4;
    }

    public static mef t() {
        return (mef) zzb.f();
    }

    @Override
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            return zzb;
                        }
                        throw null;
                    }
                    return new fqe(zzb);
                }
                return new vef();
            }
            return new v0f(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", g7f.class, g8f.class, pgf.class, waf.class, "zzh", w9f.class, agf.class});
        }
        return (byte) 1;
    }
}
