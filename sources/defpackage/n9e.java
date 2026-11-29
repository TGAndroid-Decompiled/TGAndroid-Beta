package defpackage;
public final class n9e extends nve {
    private static final n9e zzj;
    private static volatile d4f zzk;
    private int zzc;
    private float zzd;
    private float zze;
    private float zzf;
    private float zzg;
    private float zzh;
    private float zzi;

    static {
        ?? nveVar = new nve();
        zzj = nveVar;
        nve.g(n9e.class, nveVar);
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
                return new s4f(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                d4f d4fVar2 = zzk;
                if (d4fVar2 == null) {
                    synchronized (n9e.class) {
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
