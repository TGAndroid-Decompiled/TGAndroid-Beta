package defpackage;
public final class ise extends sef {
    private static final ise zzg;
    private static volatile hnf zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        ise iseVar = new ise();
        zzg = iseVar;
        sef.g(ise.class, iseVar);
    }

    @Override
    public final Object d(int i) {
        hnf hnfVar;
        switch (ste.a[i - 1]) {
            case 1:
                return new ise();
            case 2:
                return new oef(zzg);
            case 3:
                return new wnf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", iue.h, "zze", iue.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                hnf hnfVar2 = zzh;
                if (hnfVar2 == null) {
                    synchronized (ise.class) {
                        hnf hnfVar3 = zzh;
                        hnfVar = hnfVar3;
                        if (hnfVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            hnfVar = obj;
                        }
                    }
                    return hnfVar;
                }
                return hnfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                pod.b();
                break;
        }
        return null;
    }
}
