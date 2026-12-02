package defpackage;
public final class cde extends vye {
    private static final cde zzf;
    private static volatile l7f zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        ?? vyeVar = new vye();
        zzf = vyeVar;
        vye.g(cde.class, vyeVar);
    }

    @Override
    public final Object d(int i) {
        l7f l7fVar;
        switch (ude.a[i - 1]) {
            case 1:
                return new vye();
            case 2:
                return new rye(zzf);
            case 3:
                return new a8f(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                l7f l7fVar2 = zzg;
                if (l7fVar2 == null) {
                    synchronized (cde.class) {
                        l7f l7fVar3 = zzg;
                        l7fVar = l7fVar3;
                        if (l7fVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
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
