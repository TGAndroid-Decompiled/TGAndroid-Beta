package defpackage;
public final class p2f extends yfe {
    private static final p2f zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private hze zzg;
    private tze zzh;

    static {
        p2f p2fVar = new p2f();
        zzb = p2fVar;
        yfe.k(p2f.class, p2fVar);
    }

    public static void n(p2f p2fVar, ave aveVar) {
        p2fVar.zzf = aveVar;
        p2fVar.zze = 2;
    }

    public static void o(p2f p2fVar, awe aweVar) {
        p2fVar.zzf = aweVar;
        p2fVar.zze = 3;
    }

    public static void p(p2f p2fVar, qxe qxeVar) {
        qxeVar.getClass();
        p2fVar.zzf = qxeVar;
        p2fVar.zze = 7;
    }

    public static void q(p2f p2fVar, hze hzeVar) {
        hzeVar.getClass();
        p2fVar.zzg = hzeVar;
        p2fVar.zzd |= 1;
    }

    public static void r(p2f p2fVar, v3f v3fVar) {
        p2fVar.zzf = v3fVar;
        p2fVar.zze = 8;
    }

    public static void s(p2f p2fVar, k4f k4fVar) {
        p2fVar.zzf = k4fVar;
        p2fVar.zze = 4;
    }

    public static h2f t() {
        return (h2f) zzb.f();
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
                    return new aee(zzb);
                }
                return new p2f();
            }
            return new qoe(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", ave.class, awe.class, k4f.class, rye.class, "zzh", qxe.class, v3f.class});
        }
        return (byte) 1;
    }
}
