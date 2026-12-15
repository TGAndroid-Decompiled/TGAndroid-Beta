package defpackage;
public final class ohe extends f3f {
    private static final ohe zzh;
    private static volatile vbf zzi;
    private int zzc;
    private vge zzd;
    private int zze;
    private fhe zzf;
    private uge zzg;

    static {
        ?? f3fVar = new f3f();
        zzh = f3fVar;
        f3f.g(ohe.class, f3fVar);
    }

    @Override
    public final Object d(int i) {
        vbf vbfVar;
        switch (eie.a[i - 1]) {
            case 1:
                return new f3f();
            case 2:
                return new b3f(zzh);
            case 3:
                return new kcf(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                vbf vbfVar2 = zzi;
                if (vbfVar2 == null) {
                    synchronized (ohe.class) {
                        vbf vbfVar3 = zzi;
                        vbfVar = vbfVar3;
                        if (vbfVar3 == null) {
                            ?? obj = new Object();
                            zzi = obj;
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
