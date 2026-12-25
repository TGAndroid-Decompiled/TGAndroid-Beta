package defpackage;
public final class cte extends sef {
    private static final cte zzh;
    private static volatile hnf zzi;
    private int zzc;
    private jse zzd;
    private int zze;
    private tse zzf;
    private ise zzg;

    static {
        ?? sefVar = new sef();
        zzh = sefVar;
        sef.g(cte.class, sefVar);
    }

    @Override
    public final Object d(int i) {
        hnf hnfVar;
        switch (ste.a[i - 1]) {
            case 1:
                return new sef();
            case 2:
                return new oef(zzh);
            case 3:
                return new wnf(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                hnf hnfVar2 = zzi;
                if (hnfVar2 == null) {
                    synchronized (cte.class) {
                        hnf hnfVar3 = zzi;
                        hnfVar = hnfVar3;
                        if (hnfVar3 == null) {
                            ?? obj = new Object();
                            zzi = obj;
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
