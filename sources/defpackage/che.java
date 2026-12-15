package defpackage;
public final class che extends t2f {
    private static final che zzh;
    private static volatile jbf zzi;
    private int zzc;
    private jge zzd;
    private int zze;
    private tge zzf;
    private ige zzg;

    static {
        ?? t2fVar = new t2f();
        zzh = t2fVar;
        t2f.g(che.class, t2fVar);
    }

    @Override
    public final Object d(int i) {
        jbf jbfVar;
        switch (she.a[i - 1]) {
            case 1:
                return new t2f();
            case 2:
                return new p2f(zzh);
            case 3:
                return new ybf(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                jbf jbfVar2 = zzi;
                if (jbfVar2 == null) {
                    synchronized (che.class) {
                        jbf jbfVar3 = zzi;
                        jbfVar = jbfVar3;
                        if (jbfVar3 == null) {
                            ?? obj = new Object();
                            zzi = obj;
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
