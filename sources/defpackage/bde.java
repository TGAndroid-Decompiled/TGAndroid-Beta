package defpackage;
public final class bde extends vye {
    private static final bde zzj;
    private static volatile l7f zzk;
    private int zzc;
    private long zze;
    private hce zzf;
    private uce zzh;
    private jce zzi;
    private String zzd = "";
    private String zzg = "";

    static {
        bde bdeVar = new bde();
        zzj = bdeVar;
        vye.g(bde.class, bdeVar);
    }

    @Override
    public final Object d(int i) {
        l7f l7fVar;
        switch (ude.a[i - 1]) {
            case 1:
                return new bde();
            case 2:
                return new rye(zzj);
            case 3:
                return new a8f(zzj, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                l7f l7fVar2 = zzk;
                if (l7fVar2 == null) {
                    synchronized (bde.class) {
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
