package defpackage;
public final class ghe extends h3f {
    private static final ghe zzj;
    private static volatile xbf zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        ?? h3fVar = new h3f();
        zzj = h3fVar;
        h3f.g(ghe.class, h3fVar);
    }

    @Override
    public final Object d(int i) {
        xbf xbfVar;
        switch (gie.a[i - 1]) {
            case 1:
                return new h3f();
            case 2:
                return new d3f(zzj);
            case 3:
                return new mcf(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", wie.f, "zze", wie.e, "zzf", wie.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                xbf xbfVar2 = zzk;
                if (xbfVar2 == null) {
                    synchronized (ghe.class) {
                        xbf xbfVar3 = zzk;
                        xbfVar = xbfVar3;
                        if (xbfVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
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
