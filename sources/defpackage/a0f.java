package defpackage;
public final class a0f extends kde {
    private static final a0f zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private swe zzg;
    private exe zzh;

    static {
        a0f a0fVar = new a0f();
        zzb = a0fVar;
        kde.k(a0f.class, a0fVar);
    }

    public static void n(a0f a0fVar, mse mseVar) {
        a0fVar.zzf = mseVar;
        a0fVar.zze = 2;
    }

    public static void o(a0f a0fVar, mte mteVar) {
        a0fVar.zzf = mteVar;
        a0fVar.zze = 3;
    }

    public static void p(a0f a0fVar, cve cveVar) {
        cveVar.getClass();
        a0fVar.zzf = cveVar;
        a0fVar.zze = 7;
    }

    public static void q(a0f a0fVar, swe sweVar) {
        sweVar.getClass();
        a0fVar.zzg = sweVar;
        a0fVar.zzd |= 1;
    }

    public static void r(a0f a0fVar, g1f g1fVar) {
        a0fVar.zzf = g1fVar;
        a0fVar.zze = 8;
    }

    public static void s(a0f a0fVar, v1f v1fVar) {
        a0fVar.zzf = v1fVar;
        a0fVar.zze = 4;
    }

    public static sze t() {
        return (sze) zzb.f();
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
                    return new mbe(zzb);
                }
                return new a0f();
            }
            return new cme(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", mse.class, mte.class, v1f.class, cwe.class, "zzh", cve.class, g1f.class});
        }
        return (byte) 1;
    }
}
