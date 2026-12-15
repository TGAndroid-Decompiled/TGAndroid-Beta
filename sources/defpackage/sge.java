package defpackage;
public final class sge extends t2f {
    private static final sge zzj;
    private static volatile jbf zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        ?? t2fVar = new t2f();
        zzj = t2fVar;
        t2f.g(sge.class, t2fVar);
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
                return new ybf(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", iie.f, "zze", iie.e, "zzf", iie.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                jbf jbfVar2 = zzk;
                if (jbfVar2 == null) {
                    synchronized (sge.class) {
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
