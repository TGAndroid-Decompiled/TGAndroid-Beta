package defpackage;
public final class gze extends jbe {
    private static final gze zzb;
    private int zzd;
    private lse zze;
    private long zzf;

    static {
        ?? jbeVar = new jbe();
        zzb = jbeVar;
        jbe.k(gze.class, jbeVar);
    }

    public static void n(gze gzeVar, lse lseVar) {
        gzeVar.zze = lseVar;
        gzeVar.zzd |= 1;
    }

    public static void o(gze gzeVar, long j) {
        gzeVar.zzd |= 2;
        gzeVar.zzf = j;
    }

    public static vye p() {
        return (vye) zzb.f();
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
                return new jbe();
            }
            return new bke(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
