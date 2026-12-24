package defpackage;
public final class h1f extends gle {
    private static final h1f zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        h1f h1fVar = new h1f();
        zzb = h1fVar;
        gle.k(h1f.class, h1fVar);
    }

    public static void o(h1f h1fVar, f3f f3fVar) {
        h1fVar.zzh = f3fVar.a;
        h1fVar.zzd |= 2;
    }

    public static void p(h1f h1fVar, h7f h7fVar) {
        h1fVar.zzf = h7fVar;
        h1fVar.zze = 4;
    }

    public static void q(h1f h1fVar, faf fafVar) {
        h1fVar.zzf = fafVar;
        h1fVar.zze = 3;
    }

    public static void r(h1f h1fVar, int i) {
        h1fVar.zzg = i - 1;
        h1fVar.zzd |= 1;
    }

    public static p0f s() {
        return (p0f) zzb.f();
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
                    return new ije(zzb);
                }
                return new h1f();
            }
            return new xte(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", bae.c, n5f.class, faf.class, h7f.class, "zzh", bae.e});
        }
        return (byte) 1;
    }

    public final h7f n() {
        if (this.zze == 4) {
            return (h7f) this.zzf;
        }
        return h7f.o();
    }
}
