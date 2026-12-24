package defpackage;
public final class qte extends bgf {
    private static final jhf zzd = new v4d((byte) 3);
    private static final qte zze;
    private static volatile qof zzf;
    private nhf zzc = bgf.i();

    static {
        qte qteVar = new qte();
        zze = qteVar;
        bgf.g(qte.class, qteVar);
    }

    @Override
    public final Object d(int i) {
        qof qofVar;
        switch (bve.a[i - 1]) {
            case 1:
                return new qte();
            case 2:
                return new xff(zze);
            case 3:
                return new fpf(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", rve.h});
            case 4:
                return zze;
            case 5:
                qof qofVar2 = zzf;
                if (qofVar2 == null) {
                    synchronized (qte.class) {
                        qof qofVar3 = zzf;
                        qofVar = qofVar3;
                        if (qofVar3 == null) {
                            ?? obj = new Object();
                            zzf = obj;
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
