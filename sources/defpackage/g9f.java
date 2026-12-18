package defpackage;
public final class g9f extends dse {
    private static final g9f zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        g9f g9fVar = new g9f();
        zzb = g9fVar;
        dse.k(g9f.class, g9fVar);
    }

    public static void n(g9f g9fVar, String str) {
        g9fVar.zzd |= 8;
        g9fVar.zzh = str;
    }

    public static void o(g9f g9fVar, String str) {
        str.getClass();
        g9fVar.zzd |= 2;
        g9fVar.zzf = str;
    }

    public static void p(g9f g9fVar, int i) {
        g9fVar.zzd |= 16;
        g9fVar.zzi = i;
    }

    public static void q(g9f g9fVar, int i) {
        g9fVar.zzg = mke.c(i);
        g9fVar.zzd |= 4;
    }

    public static void r(g9f g9fVar, int i) {
        g9fVar.zzd |= 1;
        g9fVar.zze = i;
    }

    public static n8f s() {
        return (n8f) zzb.f();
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
                return new g9f();
            }
            return new v0f(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", yge.d, "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
