package defpackage;
public final class r1f extends afe {
    private static final r1f zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private jye zzg;
    private vye zzh;

    static {
        r1f r1fVar = new r1f();
        zzb = r1fVar;
        afe.k(r1f.class, r1fVar);
    }

    public static void n(r1f r1fVar, cue cueVar) {
        r1fVar.zzf = cueVar;
        r1fVar.zze = 2;
    }

    public static void o(r1f r1fVar, cve cveVar) {
        r1fVar.zzf = cveVar;
        r1fVar.zze = 3;
    }

    public static void p(r1f r1fVar, twe tweVar) {
        tweVar.getClass();
        r1fVar.zzf = tweVar;
        r1fVar.zze = 7;
    }

    public static void q(r1f r1fVar, jye jyeVar) {
        jyeVar.getClass();
        r1fVar.zzg = jyeVar;
        r1fVar.zzd |= 1;
    }

    public static void r(r1f r1fVar, x2f x2fVar) {
        r1fVar.zzf = x2fVar;
        r1fVar.zze = 8;
    }

    public static void s(r1f r1fVar, m3f m3fVar) {
        r1fVar.zzf = m3fVar;
        r1fVar.zze = 4;
    }

    public static j1f t() {
        return (j1f) zzb.f();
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
                    return new cde(zzb);
                }
                return new r1f();
            }
            return new rne(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", cue.class, cve.class, m3f.class, txe.class, "zzh", twe.class, x2f.class});
        }
        return (byte) 1;
    }
}
