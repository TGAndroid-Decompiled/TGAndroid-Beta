package defpackage;
public final class i9e extends bve {
    private static final i9e zzh;
    private static volatile r3f zzi;
    private int zzc;
    private p8e zzd;
    private int zze;
    private z8e zzf;
    private o8e zzg;

    static {
        ?? bveVar = new bve();
        zzh = bveVar;
        bve.g(i9e.class, bveVar);
    }

    @Override
    public final Object d(int i) {
        r3f r3fVar;
        switch (y9e.a[i - 1]) {
            case 1:
                return new bve();
            case 2:
                return new xue(zzh);
            case 3:
                return new g4f(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                r3f r3fVar2 = zzi;
                if (r3fVar2 == null) {
                    synchronized (i9e.class) {
                        r3f r3fVar3 = zzi;
                        r3fVar = r3fVar3;
                        if (r3fVar3 == null) {
                            ?? obj = new Object();
                            zzi = obj;
                            r3fVar = obj;
                        }
                    }
                    return r3fVar;
                }
                return r3fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                m6d.a();
                break;
        }
        return null;
    }
}
