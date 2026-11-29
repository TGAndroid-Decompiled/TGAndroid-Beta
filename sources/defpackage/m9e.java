package defpackage;
public final class m9e extends nve {
    private static final m9e zzj;
    private static volatile d4f zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        ?? nveVar = new nve();
        zzj = nveVar;
        nve.g(m9e.class, nveVar);
    }

    @Override
    public final Object d(int i) {
        d4f d4fVar;
        switch (mae.a[i - 1]) {
            case 1:
                return new nve();
            case 2:
                return new jve(zzj);
            case 3:
                return new s4f(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", cbe.f, "zze", cbe.e, "zzf", cbe.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                d4f d4fVar2 = zzk;
                if (d4fVar2 == null) {
                    synchronized (m9e.class) {
                        d4f d4fVar3 = zzk;
                        d4fVar = d4fVar3;
                        if (d4fVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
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
