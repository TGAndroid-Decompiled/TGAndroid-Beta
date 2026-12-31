package defpackage;
public final class d2i extends ofh {
    private static final d2i zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private uyh zzg;
    private gzh zzh;

    static {
        d2i d2iVar = new d2i();
        zzb = d2iVar;
        ofh.k(d2i.class, d2iVar);
    }

    public static void n(d2i d2iVar, ouh ouhVar) {
        d2iVar.zzf = ouhVar;
        d2iVar.zze = 2;
    }

    public static void o(d2i d2iVar, ovh ovhVar) {
        d2iVar.zzf = ovhVar;
        d2iVar.zze = 3;
    }

    public static void p(d2i d2iVar, exh exhVar) {
        exhVar.getClass();
        d2iVar.zzf = exhVar;
        d2iVar.zze = 7;
    }

    public static void q(d2i d2iVar, uyh uyhVar) {
        uyhVar.getClass();
        d2iVar.zzg = uyhVar;
        d2iVar.zzd |= 1;
    }

    public static void r(d2i d2iVar, j3i j3iVar) {
        d2iVar.zzf = j3iVar;
        d2iVar.zze = 8;
    }

    public static void s(d2i d2iVar, x3i x3iVar) {
        d2iVar.zzf = x3iVar;
        d2iVar.zze = 4;
    }

    public static u1i t() {
        return (u1i) zzb.f();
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
                    return new qdh(zzb);
                }
                return new d2i();
            }
            return new eoh(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", ouh.class, ovh.class, x3i.class, eyh.class, "zzh", exh.class, j3i.class});
        }
        return (byte) 1;
    }
}
