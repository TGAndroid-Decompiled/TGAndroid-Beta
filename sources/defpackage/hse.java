package defpackage;
public final class hse extends sef {
    private static final agf zzd = new k3d((byte) 3);
    private static final hse zze;
    private static volatile hnf zzf;
    private egf zzc = sef.i();

    static {
        hse hseVar = new hse();
        zze = hseVar;
        sef.g(hse.class, hseVar);
    }

    @Override
    public final Object d(int i) {
        hnf hnfVar;
        switch (ste.a[i - 1]) {
            case 1:
                return new hse();
            case 2:
                return new oef(zze);
            case 3:
                return new wnf(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", iue.h});
            case 4:
                return zze;
            case 5:
                hnf hnfVar2 = zzf;
                if (hnfVar2 == null) {
                    synchronized (hse.class) {
                        hnf hnfVar3 = zzf;
                        hnfVar = hnfVar3;
                        if (hnfVar3 == null) {
                            ?? obj = new Object();
                            zzf = obj;
                            hnfVar = obj;
                        }
                    }
                    return hnfVar;
                }
                return hnfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                pod.b();
                break;
        }
        return null;
    }
}
