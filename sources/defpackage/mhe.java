package defpackage;
public final class mhe extends f3f {
    private static final mhe zzf;
    private static volatile vbf zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        ?? f3fVar = new f3f();
        zzf = f3fVar;
        f3f.g(mhe.class, f3fVar);
    }

    @Override
    public final Object d(int i) {
        vbf vbfVar;
        switch (eie.a[i - 1]) {
            case 1:
                return new f3f();
            case 2:
                return new b3f(zzf);
            case 3:
                return new kcf(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                vbf vbfVar2 = zzg;
                if (vbfVar2 == null) {
                    synchronized (mhe.class) {
                        vbf vbfVar3 = zzg;
                        vbfVar = vbfVar3;
                        if (vbfVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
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
