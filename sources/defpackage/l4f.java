package defpackage;
public final class l4f extends vhe {
    private static final l4f zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private d1f zzg;
    private p1f zzh;

    static {
        l4f l4fVar = new l4f();
        zzb = l4fVar;
        vhe.k(l4f.class, l4fVar);
    }

    public static void n(l4f l4fVar, xwe xweVar) {
        l4fVar.zzf = xweVar;
        l4fVar.zze = 2;
    }

    public static void o(l4f l4fVar, xxe xxeVar) {
        l4fVar.zzf = xxeVar;
        l4fVar.zze = 3;
    }

    public static void p(l4f l4fVar, nze nzeVar) {
        nzeVar.getClass();
        l4fVar.zzf = nzeVar;
        l4fVar.zze = 7;
    }

    public static void q(l4f l4fVar, d1f d1fVar) {
        d1fVar.getClass();
        l4fVar.zzg = d1fVar;
        l4fVar.zzd |= 1;
    }

    public static void r(l4f l4fVar, r5f r5fVar) {
        l4fVar.zzf = r5fVar;
        l4fVar.zze = 8;
    }

    public static void s(l4f l4fVar, g6f g6fVar) {
        l4fVar.zzf = g6fVar;
        l4fVar.zze = 4;
    }

    public static d4f t() {
        return (d4f) zzb.f();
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
                    return new xfe(zzb);
                }
                return new l4f();
            }
            return new nqe(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", xwe.class, xxe.class, g6f.class, n0f.class, "zzh", nze.class, r5f.class});
        }
        return (byte) 1;
    }
}
