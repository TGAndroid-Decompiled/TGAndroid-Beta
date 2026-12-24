package defpackage;
public final class rte extends bgf {
    private static final rte zzg;
    private static volatile qof zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        rte rteVar = new rte();
        zzg = rteVar;
        bgf.g(rte.class, rteVar);
    }

    @Override
    public final Object d(int i) {
        qof qofVar;
        switch (bve.a[i - 1]) {
            case 1:
                return new rte();
            case 2:
                return new xff(zzg);
            case 3:
                return new fpf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", rve.h, "zze", rve.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                qof qofVar2 = zzh;
                if (qofVar2 == null) {
                    synchronized (rte.class) {
                        qof qofVar3 = zzh;
                        qofVar = qofVar3;
                        if (qofVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            qofVar = obj;
                        }
                    }
                    return qofVar;
                }
                return qofVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                uod.b();
                break;
        }
        return null;
    }
}
