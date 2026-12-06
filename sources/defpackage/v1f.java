package defpackage;
public final class v1f extends ffe {
    private static final v1f zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private nye zzg;
    private zye zzh;

    static {
        v1f v1fVar = new v1f();
        zzb = v1fVar;
        ffe.k(v1f.class, v1fVar);
    }

    public static void n(v1f v1fVar, hue hueVar) {
        v1fVar.zzf = hueVar;
        v1fVar.zze = 2;
    }

    public static void o(v1f v1fVar, hve hveVar) {
        v1fVar.zzf = hveVar;
        v1fVar.zze = 3;
    }

    public static void p(v1f v1fVar, xwe xweVar) {
        xweVar.getClass();
        v1fVar.zzf = xweVar;
        v1fVar.zze = 7;
    }

    public static void q(v1f v1fVar, nye nyeVar) {
        nyeVar.getClass();
        v1fVar.zzg = nyeVar;
        v1fVar.zzd |= 1;
    }

    public static void r(v1f v1fVar, b3f b3fVar) {
        v1fVar.zzf = b3fVar;
        v1fVar.zze = 8;
    }

    public static void s(v1f v1fVar, q3f q3fVar) {
        v1fVar.zzf = q3fVar;
        v1fVar.zze = 4;
    }

    public static n1f t() {
        return (n1f) zzb.f();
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
                    return new hde(zzb);
                }
                return new v1f();
            }
            return new xne(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", hue.class, hve.class, q3f.class, xxe.class, "zzh", xwe.class, b3f.class});
        }
        return (byte) 1;
    }
}
