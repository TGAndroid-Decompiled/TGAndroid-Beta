package defpackage;
public final class nif extends sue {
    private static final nif zzb;
    private int zzd;
    private tbf zze;
    private long zzf;

    static {
        ?? sueVar = new sue();
        zzb = sueVar;
        sue.k(nif.class, sueVar);
    }

    public static void n(nif nifVar, tbf tbfVar) {
        nifVar.zze = tbfVar;
        nifVar.zzd |= 1;
    }

    public static void o(nif nifVar, long j) {
        nifVar.zzd |= 2;
        nifVar.zzf = j;
    }

    public static cif p() {
        return (cif) zzb.f();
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
                return new sue();
            }
            return new j3f(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
