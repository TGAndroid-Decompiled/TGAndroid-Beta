package defpackage;
public final class tge extends f3f {
    private static final m4f zzd = new ukd((byte) 2);
    private static final tge zze;
    private static volatile vbf zzf;
    private r4f zzc = f3f.i();

    static {
        tge tgeVar = new tge();
        zze = tgeVar;
        f3f.g(tge.class, tgeVar);
    }

    @Override
    public final Object d(int i) {
        vbf vbfVar;
        switch (eie.a[i - 1]) {
            case 1:
                return new tge();
            case 2:
                return new b3f(zze);
            case 3:
                return new kcf(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", uie.h});
            case 4:
                return zze;
            case 5:
                vbf vbfVar2 = zzf;
                if (vbfVar2 == null) {
                    synchronized (tge.class) {
                        vbf vbfVar3 = zzf;
                        vbfVar = vbfVar3;
                        if (vbfVar3 == null) {
                            ?? obj = new Object();
                            zzf = obj;
                            vbfVar = obj;
                        }
                    }
                    return vbfVar;
                }
                return vbfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                zad.b();
                break;
        }
        return null;
    }
}
