package defpackage;
public final class kse extends ice {
    private static final kse zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        kse kseVar = new kse();
        zzb = kseVar;
        ice.k(kse.class, kseVar);
    }

    public static void o(kse kseVar, jue jueVar) {
        kseVar.zzh = jueVar.a;
        kseVar.zzd |= 2;
    }

    public static void p(kse kseVar, lye lyeVar) {
        kseVar.zzf = lyeVar;
        kseVar.zze = 4;
    }

    public static void q(kse kseVar, j1f j1fVar) {
        kseVar.zzf = j1fVar;
        kseVar.zze = 3;
    }

    public static void r(kse kseVar, int i) {
        kseVar.zzg = i - 1;
        kseVar.zzd |= 1;
    }

    public static sre s() {
        return (sre) zzb.f();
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
                    return new kae(zzb);
                }
                return new kse();
            }
            return new ale(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", d1e.c, rwe.class, j1f.class, lye.class, "zzh", d1e.e});
        }
        return (byte) 1;
    }

    public final lye n() {
        if (this.zze == 4) {
            return (lye) this.zzf;
        }
        return lye.o();
    }
}
