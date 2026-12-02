package defpackage;
public final class gde extends vye {
    private static final gde zzi;
    private static volatile l7f zzj;
    private int zzc;
    private nce zzd;
    private bde zze;
    private xce zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? vyeVar = new vye();
        zzi = vyeVar;
        vye.g(gde.class, vyeVar);
    }

    public static fde k() {
        return (fde) ((rye) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        l7f l7fVar;
        switch (ude.a[i - 1]) {
            case 1:
                return new vye();
            case 2:
                return new rye(zzi);
            case 3:
                return new a8f(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                l7f l7fVar2 = zzj;
                if (l7fVar2 == null) {
                    synchronized (gde.class) {
                        l7f l7fVar3 = zzj;
                        l7fVar = l7fVar3;
                        if (l7fVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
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

    public final void j(xce xceVar) {
        this.zzf = xceVar;
        this.zzc |= 4;
    }
}
