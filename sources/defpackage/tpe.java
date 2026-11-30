package defpackage;
public final class tpe extends p9e {
    private static final tpe zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        tpe tpeVar = new tpe();
        zzb = tpeVar;
        p9e.k(tpe.class, tpeVar);
    }

    public static void o(tpe tpeVar, rre rreVar) {
        tpeVar.zzh = rreVar.a;
        tpeVar.zzd |= 2;
    }

    public static void p(tpe tpeVar, tve tveVar) {
        tpeVar.zzf = tveVar;
        tpeVar.zze = 4;
    }

    public static void q(tpe tpeVar, rye ryeVar) {
        tpeVar.zzf = ryeVar;
        tpeVar.zze = 3;
    }

    public static void r(tpe tpeVar, int i) {
        tpeVar.zzg = i - 1;
        tpeVar.zzd |= 1;
    }

    public static bpe s() {
        return (bpe) zzb.f();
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
                    return new r7e(zzb);
                }
                return new tpe();
            }
            return new iie(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", lyd.c, zte.class, rye.class, tve.class, "zzh", lyd.e});
        }
        return (byte) 1;
    }

    public final tve n() {
        if (this.zze == 4) {
            return (tve) this.zzf;
        }
        return tve.o();
    }
}
