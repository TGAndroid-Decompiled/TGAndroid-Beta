package defpackage;
public final class ahe extends t2f {
    private static final ahe zzf;
    private static volatile jbf zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        ?? t2fVar = new t2f();
        zzf = t2fVar;
        t2f.g(ahe.class, t2fVar);
    }

    @Override
    public final Object d(int i) {
        jbf jbfVar;
        switch (she.a[i - 1]) {
            case 1:
                return new t2f();
            case 2:
                return new p2f(zzf);
            case 3:
                return new ybf(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                jbf jbfVar2 = zzg;
                if (jbfVar2 == null) {
                    synchronized (ahe.class) {
                        jbf jbfVar3 = zzg;
                        jbfVar = jbfVar3;
                        if (jbfVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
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
