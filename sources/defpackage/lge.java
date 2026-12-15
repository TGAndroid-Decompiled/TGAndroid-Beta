package defpackage;
public final class lge extends t2f {
    private static final lge zzl;
    private static volatile jbf zzm;
    private int zzc;
    private boolean zze;
    private int zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private boolean zzk;
    private String zzd = "";
    private String zzj = "";

    static {
        lge lgeVar = new lge();
        zzl = lgeVar;
        t2f.g(lge.class, lgeVar);
    }

    @Override
    public final Object d(int i) {
        jbf jbfVar;
        switch (she.a[i - 1]) {
            case 1:
                return new lge();
            case 2:
                return new p2f(zzl);
            case 3:
                return new ybf(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဌ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဈ\u0006\bဇ\u0007", new Object[]{"zzc", "zzd", "zze", "zzf", iie.b, "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzl;
            case 5:
                jbf jbfVar2 = zzm;
                if (jbfVar2 == null) {
                    synchronized (lge.class) {
                        jbf jbfVar3 = zzm;
                        jbfVar = jbfVar3;
                        if (jbfVar3 == null) {
                            ?? obj = new Object();
                            zzm = obj;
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
