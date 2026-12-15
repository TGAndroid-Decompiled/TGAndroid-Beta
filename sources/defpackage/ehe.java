package defpackage;
public final class ehe extends f3f {
    private static final ehe zzj;
    private static volatile vbf zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        ?? f3fVar = new f3f();
        zzj = f3fVar;
        f3f.g(ehe.class, f3fVar);
    }

    @Override
    public final Object d(int i) {
        vbf vbfVar;
        switch (eie.a[i - 1]) {
            case 1:
                return new f3f();
            case 2:
                return new b3f(zzj);
            case 3:
                return new kcf(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", uie.f, "zze", uie.e, "zzf", uie.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                vbf vbfVar2 = zzk;
                if (vbfVar2 == null) {
                    synchronized (ehe.class) {
                        vbf vbfVar3 = zzk;
                        vbfVar = vbfVar3;
                        if (vbfVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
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
