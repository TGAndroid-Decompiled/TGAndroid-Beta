package defpackage;
public final class qke extends p6f {
    private static final qke zzj;
    private static volatile fff zzk;
    private int zzc;
    private float zzd;
    private float zze;
    private float zzf;
    private float zzg;
    private float zzh;
    private float zzi;

    static {
        ?? p6fVar = new p6f();
        zzj = p6fVar;
        p6f.g(qke.class, p6fVar);
    }

    @Override
    public final Object d(int i) {
        fff fffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new p6f();
            case 2:
                return new l6f(zzj);
            case 3:
                return new uff(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                fff fffVar2 = zzk;
                if (fffVar2 == null) {
                    synchronized (qke.class) {
                        fff fffVar3 = zzk;
                        fffVar = fffVar3;
                        if (fffVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
                            fffVar = obj;
                        }
                    }
                    return fffVar;
                }
                return fffVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                hed.b();
                break;
        }
        return null;
    }
}
