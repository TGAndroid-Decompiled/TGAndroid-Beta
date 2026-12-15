package defpackage;
public final class qhe extends h3f {
    private static final qhe zzh;
    private static volatile xbf zzi;
    private int zzc;
    private xge zzd;
    private int zze;
    private hhe zzf;
    private wge zzg;

    static {
        ?? h3fVar = new h3f();
        zzh = h3fVar;
        h3f.g(qhe.class, h3fVar);
    }

    @Override
    public final Object d(int i) {
        xbf xbfVar;
        switch (gie.a[i - 1]) {
            case 1:
                return new h3f();
            case 2:
                return new d3f(zzh);
            case 3:
                return new mcf(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                xbf xbfVar2 = zzi;
                if (xbfVar2 == null) {
                    synchronized (qhe.class) {
                        xbf xbfVar3 = zzi;
                        xbfVar = xbfVar3;
                        if (xbfVar3 == null) {
                            ?? obj = new Object();
                            zzi = obj;
                            xbfVar = obj;
                        }
                    }
                    return xbfVar;
                }
                return xbfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                bbd.b();
                break;
        }
        return null;
    }
}
