package defpackage;
public final class ate extends sef {
    private static final ate zzf;
    private static volatile hnf zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        ?? sefVar = new sef();
        zzf = sefVar;
        sef.g(ate.class, sefVar);
    }

    @Override
    public final Object d(int i) {
        hnf hnfVar;
        switch (ste.a[i - 1]) {
            case 1:
                return new sef();
            case 2:
                return new oef(zzf);
            case 3:
                return new wnf(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                hnf hnfVar2 = zzg;
                if (hnfVar2 == null) {
                    synchronized (ate.class) {
                        hnf hnfVar3 = zzg;
                        hnfVar = hnfVar3;
                        if (hnfVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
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
