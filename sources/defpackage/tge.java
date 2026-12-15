package defpackage;
public final class tge extends t2f {
    private static final tge zzj;
    private static volatile jbf zzk;
    private int zzc;
    private float zzd;
    private float zze;
    private float zzf;
    private float zzg;
    private float zzh;
    private float zzi;

    static {
        ?? t2fVar = new t2f();
        zzj = t2fVar;
        t2f.g(tge.class, t2fVar);
    }

    @Override
    public final Object d(int i) {
        jbf jbfVar;
        switch (she.a[i - 1]) {
            case 1:
                return new t2f();
            case 2:
                return new p2f(zzj);
            case 3:
                return new ybf(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                jbf jbfVar2 = zzk;
                if (jbfVar2 == null) {
                    synchronized (tge.class) {
                        jbf jbfVar3 = zzk;
                        jbfVar = jbfVar3;
                        if (jbfVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
                            jbfVar = obj;
                        }
                    }
                    return jbfVar;
                }
                return jbfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                oad.b();
                break;
        }
        return null;
    }
}
