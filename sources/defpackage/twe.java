package defpackage;
public final class twe extends dae {
    private static final twe zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private lte zzg;
    private xte zzh;

    static {
        twe tweVar = new twe();
        zzb = tweVar;
        dae.k(twe.class, tweVar);
    }

    public static void n(twe tweVar, fpe fpeVar) {
        tweVar.zzf = fpeVar;
        tweVar.zze = 2;
    }

    public static void o(twe tweVar, fqe fqeVar) {
        tweVar.zzf = fqeVar;
        tweVar.zze = 3;
    }

    public static void p(twe tweVar, vre vreVar) {
        vreVar.getClass();
        tweVar.zzf = vreVar;
        tweVar.zze = 7;
    }

    public static void q(twe tweVar, lte lteVar) {
        lteVar.getClass();
        tweVar.zzg = lteVar;
        tweVar.zzd |= 1;
    }

    public static void r(twe tweVar, zxe zxeVar) {
        tweVar.zzf = zxeVar;
        tweVar.zze = 8;
    }

    public static void s(twe tweVar, oye oyeVar) {
        tweVar.zzf = oyeVar;
        tweVar.zze = 4;
    }

    public static kwe t() {
        return (kwe) zzb.f();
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
                    return new f8e(zzb);
                }
                return new twe();
            }
            return new vie(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", fpe.class, fqe.class, oye.class, vse.class, "zzh", vre.class, zxe.class});
        }
        return (byte) 1;
    }
}
