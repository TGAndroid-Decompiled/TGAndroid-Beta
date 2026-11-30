package defpackage;
public final class lre extends jbe {
    private static final lre zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        lre lreVar = new lre();
        zzb = lreVar;
        jbe.k(lre.class, lreVar);
    }

    public static void o(lre lreVar, kte kteVar) {
        lreVar.zzh = kteVar.a;
        lreVar.zzd |= 2;
    }

    public static void p(lre lreVar, mxe mxeVar) {
        lreVar.zzf = mxeVar;
        lreVar.zze = 4;
    }

    public static void q(lre lreVar, k0f k0fVar) {
        lreVar.zzf = k0fVar;
        lreVar.zze = 3;
    }

    public static void r(lre lreVar, int i) {
        lreVar.zzg = i - 1;
        lreVar.zzd |= 1;
    }

    public static tqe s() {
        return (tqe) zzb.f();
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
                return new lre();
            }
            return new bke(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", e0e.c, sve.class, k0f.class, mxe.class, "zzh", e0e.e});
        }
        return (byte) 1;
    }

    public final mxe n() {
        if (this.zze == 4) {
            return (mxe) this.zzf;
        }
        return mxe.o();
    }
}
