package defpackage;
public final class taf extends sue {
    private static final taf zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        taf tafVar = new taf();
        zzb = tafVar;
        sue.k(taf.class, tafVar);
    }

    public static void o(taf tafVar, rcf rcfVar) {
        tafVar.zzh = rcfVar.a;
        tafVar.zzd |= 2;
    }

    public static void p(taf tafVar, tgf tgfVar) {
        tafVar.zzf = tgfVar;
        tafVar.zze = 4;
    }

    public static void q(taf tafVar, rjf rjfVar) {
        tafVar.zzf = rjfVar;
        tafVar.zze = 3;
    }

    public static void r(taf tafVar, int i) {
        tafVar.zzg = i - 1;
        tafVar.zzd |= 1;
    }

    public static baf s() {
        return (baf) zzb.f();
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
                    return new use(zzb);
                }
                return new taf();
            }
            return new j3f(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", oje.c, zef.class, rjf.class, tgf.class, "zzh", oje.e});
        }
        return (byte) 1;
    }

    public final tgf n() {
        if (this.zze == 4) {
            return (tgf) this.zzf;
        }
        return tgf.o();
    }
}
