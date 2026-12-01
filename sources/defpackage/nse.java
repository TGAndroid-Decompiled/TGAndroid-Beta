package defpackage;
public final class nse extends lce {
    private static final nse zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        nse nseVar = new nse();
        zzb = nseVar;
        lce.k(nse.class, nseVar);
    }

    public static void o(nse nseVar, mue mueVar) {
        nseVar.zzh = mueVar.a;
        nseVar.zzd |= 2;
    }

    public static void p(nse nseVar, oye oyeVar) {
        nseVar.zzf = oyeVar;
        nseVar.zze = 4;
    }

    public static void q(nse nseVar, m1f m1fVar) {
        nseVar.zzf = m1fVar;
        nseVar.zze = 3;
    }

    public static void r(nse nseVar, int i) {
        nseVar.zzg = i - 1;
        nseVar.zzd |= 1;
    }

    public static vre s() {
        return (vre) zzb.f();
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
                    return new nae(zzb);
                }
                return new nse();
            }
            return new dle(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", g1e.c, uwe.class, m1f.class, oye.class, "zzh", g1e.e});
        }
        return (byte) 1;
    }

    public final oye n() {
        if (this.zze == 4) {
            return (oye) this.zzf;
        }
        return oye.o();
    }
}
