package defpackage;
public final class puh extends a8h {
    private static final puh zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private grh zzg;
    private srh zzh;

    static {
        puh puhVar = new puh();
        zzb = puhVar;
        a8h.k(puh.class, puhVar);
    }

    public static void n(puh puhVar, anh anhVar) {
        puhVar.zzf = anhVar;
        puhVar.zze = 2;
    }

    public static void o(puh puhVar, aoh aohVar) {
        puhVar.zzf = aohVar;
        puhVar.zze = 3;
    }

    public static void p(puh puhVar, qph qphVar) {
        qphVar.getClass();
        puhVar.zzf = qphVar;
        puhVar.zze = 7;
    }

    public static void q(puh puhVar, grh grhVar) {
        grhVar.getClass();
        puhVar.zzg = grhVar;
        puhVar.zzd |= 1;
    }

    public static void r(puh puhVar, uvh uvhVar) {
        puhVar.zzf = uvhVar;
        puhVar.zze = 8;
    }

    public static void s(puh puhVar, jwh jwhVar) {
        puhVar.zzf = jwhVar;
        puhVar.zze = 4;
    }

    public static guh t() {
        return (guh) zzb.f();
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
                    return new c6h(zzb);
                }
                return new puh();
            }
            return new qgh(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", anh.class, aoh.class, jwh.class, qqh.class, "zzh", qph.class, uvh.class});
        }
        return (byte) 1;
    }
}
