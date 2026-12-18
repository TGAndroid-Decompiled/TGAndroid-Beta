package defpackage;
public final class g8f extends dse {
    private static final g8f zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        g8f g8fVar = new g8f();
        zzb = g8fVar;
        dse.k(g8f.class, g8fVar);
    }

    public static void o(g8f g8fVar, eaf eafVar) {
        g8fVar.zzh = eafVar.a;
        g8fVar.zzd |= 2;
    }

    public static void p(g8f g8fVar, gef gefVar) {
        g8fVar.zzf = gefVar;
        g8fVar.zze = 4;
    }

    public static void q(g8f g8fVar, ehf ehfVar) {
        g8fVar.zzf = ehfVar;
        g8fVar.zze = 3;
    }

    public static void r(g8f g8fVar, int i) {
        g8fVar.zzg = i - 1;
        g8fVar.zzd |= 1;
    }

    public static o7f s() {
        return (o7f) zzb.f();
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
                    return new fqe(zzb);
                }
                return new g8f();
            }
            return new v0f(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", yge.c, mcf.class, ehf.class, gef.class, "zzh", yge.e});
        }
        return (byte) 1;
    }

    public final gef n() {
        if (this.zze == 4) {
            return (gef) this.zzf;
        }
        return gef.o();
    }
}
