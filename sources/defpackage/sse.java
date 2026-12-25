package defpackage;
public final class sse extends sef {
    private static final sse zzj;
    private static volatile hnf zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        ?? sefVar = new sef();
        zzj = sefVar;
        sef.g(sse.class, sefVar);
    }

    @Override
    public final Object d(int i) {
        hnf hnfVar;
        switch (ste.a[i - 1]) {
            case 1:
                return new sef();
            case 2:
                return new oef(zzj);
            case 3:
                return new wnf(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", iue.f, "zze", iue.e, "zzf", iue.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                hnf hnfVar2 = zzk;
                if (hnfVar2 == null) {
                    synchronized (sse.class) {
                        hnf hnfVar3 = zzk;
                        hnfVar = hnfVar3;
                        if (hnfVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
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
