package defpackage;
public final class u9e extends nve {
    private static final u9e zzf;
    private static volatile d4f zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        ?? nveVar = new nve();
        zzf = nveVar;
        nve.g(u9e.class, nveVar);
    }

    @Override
    public final Object d(int i) {
        d4f d4fVar;
        switch (mae.a[i - 1]) {
            case 1:
                return new nve();
            case 2:
                return new jve(zzf);
            case 3:
                return new s4f(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                d4f d4fVar2 = zzg;
                if (d4fVar2 == null) {
                    synchronized (u9e.class) {
                        d4f d4fVar3 = zzg;
                        d4fVar = d4fVar3;
                        if (d4fVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
                            d4fVar = obj;
                        }
                    }
                    return d4fVar;
                }
                return d4fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                w3d.b();
                break;
        }
        return null;
    }
}
