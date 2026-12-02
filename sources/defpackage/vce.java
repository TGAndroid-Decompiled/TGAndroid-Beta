package defpackage;
public final class vce extends vye {
    private static final vce zzj;
    private static volatile l7f zzk;
    private int zzc;
    private float zzd;
    private float zze;
    private float zzf;
    private float zzg;
    private float zzh;
    private float zzi;

    static {
        ?? vyeVar = new vye();
        zzj = vyeVar;
        vye.g(vce.class, vyeVar);
    }

    @Override
    public final Object d(int i) {
        l7f l7fVar;
        switch (ude.a[i - 1]) {
            case 1:
                return new vye();
            case 2:
                return new rye(zzj);
            case 3:
                return new a8f(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                l7f l7fVar2 = zzk;
                if (l7fVar2 == null) {
                    synchronized (vce.class) {
                        l7f l7fVar3 = zzk;
                        l7fVar = l7fVar3;
                        if (l7fVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
                            l7fVar = obj;
                        }
                    }
                    return l7fVar;
                }
                return l7fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                h7d.b();
                break;
        }
        return null;
    }
}
