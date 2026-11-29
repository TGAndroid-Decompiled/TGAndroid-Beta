package defpackage;
public final class b9e extends nve {
    private static final uwe zzd = new bdd((byte) 2);
    private static final b9e zze;
    private static volatile d4f zzf;
    private zwe zzc = nve.i();

    static {
        b9e b9eVar = new b9e();
        zze = b9eVar;
        nve.g(b9e.class, b9eVar);
    }

    @Override
    public final Object d(int i) {
        d4f d4fVar;
        switch (mae.a[i - 1]) {
            case 1:
                return new b9e();
            case 2:
                return new jve(zze);
            case 3:
                return new s4f(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", cbe.h});
            case 4:
                return zze;
            case 5:
                d4f d4fVar2 = zzf;
                if (d4fVar2 == null) {
                    synchronized (b9e.class) {
                        d4f d4fVar3 = zzf;
                        d4fVar = d4fVar3;
                        if (d4fVar3 == null) {
                            ?? obj = new Object();
                            zzf = obj;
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
