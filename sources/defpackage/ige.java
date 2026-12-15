package defpackage;
public final class ige extends t2f {
    private static final ige zzg;
    private static volatile jbf zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        ige igeVar = new ige();
        zzg = igeVar;
        t2f.g(ige.class, igeVar);
    }

    @Override
    public final Object d(int i) {
        jbf jbfVar;
        switch (she.a[i - 1]) {
            case 1:
                return new ige();
            case 2:
                return new p2f(zzg);
            case 3:
                return new ybf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", iie.h, "zze", iie.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                jbf jbfVar2 = zzh;
                if (jbfVar2 == null) {
                    synchronized (ige.class) {
                        jbf jbfVar3 = zzh;
                        jbfVar = jbfVar3;
                        if (jbfVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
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
