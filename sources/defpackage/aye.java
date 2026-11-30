package defpackage;
public final class aye extends jbe {
    private static final aye zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private sue zzg;
    private eve zzh;

    static {
        aye ayeVar = new aye();
        zzb = ayeVar;
        jbe.k(aye.class, ayeVar);
    }

    public static void n(aye ayeVar, lqe lqeVar) {
        ayeVar.zzf = lqeVar;
        ayeVar.zze = 2;
    }

    public static void o(aye ayeVar, lre lreVar) {
        ayeVar.zzf = lreVar;
        ayeVar.zze = 3;
    }

    public static void p(aye ayeVar, cte cteVar) {
        cteVar.getClass();
        ayeVar.zzf = cteVar;
        ayeVar.zze = 7;
    }

    public static void q(aye ayeVar, sue sueVar) {
        sueVar.getClass();
        ayeVar.zzg = sueVar;
        ayeVar.zzd |= 1;
    }

    public static void r(aye ayeVar, gze gzeVar) {
        ayeVar.zzf = gzeVar;
        ayeVar.zze = 8;
    }

    public static void s(aye ayeVar, vze vzeVar) {
        ayeVar.zzf = vzeVar;
        ayeVar.zze = 4;
    }

    public static sxe t() {
        return (sxe) zzb.f();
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
                    return new l9e(zzb);
                }
                return new aye();
            }
            return new bke(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", lqe.class, lre.class, vze.class, cue.class, "zzh", cte.class, gze.class});
        }
        return (byte) 1;
    }
}
