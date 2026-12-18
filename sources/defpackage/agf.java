package defpackage;
public final class agf extends dse {
    private static final agf zzb;
    private int zzd;
    private g9f zze;
    private long zzf;

    static {
        ?? dseVar = new dse();
        zzb = dseVar;
        dse.k(agf.class, dseVar);
    }

    public static void n(agf agfVar, g9f g9fVar) {
        agfVar.zze = g9fVar;
        agfVar.zzd |= 1;
    }

    public static void o(agf agfVar, long j) {
        agfVar.zzd |= 2;
        agfVar.zzf = j;
    }

    public static pff p() {
        return (pff) zzb.f();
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
                return new dse();
            }
            return new v0f(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
