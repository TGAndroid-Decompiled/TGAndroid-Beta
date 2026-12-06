package defpackage;
public final class eee extends p0f {
    private static final eee zzg;
    private static volatile f9f zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        eee eeeVar = new eee();
        zzg = eeeVar;
        p0f.g(eee.class, eeeVar);
    }

    @Override
    public final Object d(int i) {
        f9f f9fVar;
        switch (ofe.a[i - 1]) {
            case 1:
                return new eee();
            case 2:
                return new l0f(zzg);
            case 3:
                return new u9f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", ege.h, "zze", ege.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                f9f f9fVar2 = zzh;
                if (f9fVar2 == null) {
                    synchronized (eee.class) {
                        f9f f9fVar3 = zzh;
                        f9fVar = f9fVar3;
                        if (f9fVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            f9fVar = obj;
                        }
                    }
                    return f9fVar;
                }
                return f9fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                i8d.b();
                break;
        }
        return null;
    }
}
