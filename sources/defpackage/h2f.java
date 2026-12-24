package defpackage;
public final class h2f extends gle {
    private static final h2f zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        h2f h2fVar = new h2f();
        zzb = h2fVar;
        gle.k(h2f.class, h2fVar);
    }

    public static void n(h2f h2fVar, String str) {
        h2fVar.zzd |= 8;
        h2fVar.zzh = str;
    }

    public static void o(h2f h2fVar, String str) {
        str.getClass();
        h2fVar.zzd |= 2;
        h2fVar.zzf = str;
    }

    public static void p(h2f h2fVar, int i) {
        h2fVar.zzd |= 16;
        h2fVar.zzi = i;
    }

    public static void q(h2f h2fVar, int i) {
        h2fVar.zzg = m0c.e(i);
        h2fVar.zzd |= 4;
    }

    public static void r(h2f h2fVar, int i) {
        h2fVar.zzd |= 1;
        h2fVar.zze = i;
    }

    public static o1f s() {
        return (o1f) zzb.f();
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
                return new h2f();
            }
            return new xte(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", bae.d, "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
