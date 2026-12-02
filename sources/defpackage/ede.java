package defpackage;
public final class ede extends vye {
    private static final ede zzh;
    private static volatile l7f zzi;
    private int zzc;
    private lce zzd;
    private int zze;
    private vce zzf;
    private kce zzg;

    static {
        ?? vyeVar = new vye();
        zzh = vyeVar;
        vye.g(ede.class, vyeVar);
    }

    @Override
    public final Object d(int i) {
        l7f l7fVar;
        switch (ude.a[i - 1]) {
            case 1:
                return new vye();
            case 2:
                return new rye(zzh);
            case 3:
                return new a8f(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                l7f l7fVar2 = zzi;
                if (l7fVar2 == null) {
                    synchronized (ede.class) {
                        l7f l7fVar3 = zzi;
                        l7fVar = l7fVar3;
                        if (l7fVar3 == null) {
                            ?? obj = new Object();
                            zzi = obj;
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
