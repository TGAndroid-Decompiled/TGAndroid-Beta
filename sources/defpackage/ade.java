package defpackage;
public final class ade extends vye {
    private static final ade zzi;
    private static volatile l7f zzj;
    private int zzc;
    private int zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;

    static {
        ?? vyeVar = new vye();
        zzi = vyeVar;
        vye.g(ade.class, vyeVar);
    }

    public static zce j() {
        return (zce) ((rye) zzi.d(5));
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
                return new a8f(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0004\u0005ဂ\u0003", new Object[]{"zzc", "zzd", kee.g, "zze", "zzf", "zzh", "zzg"});
            case 4:
                return zzi;
            case 5:
                l7f l7fVar2 = zzj;
                if (l7fVar2 == null) {
                    synchronized (ade.class) {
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

    public final void k(long j) {
        this.zzc |= 2;
        this.zze = j;
    }

    public final void l(long j) {
        this.zzc |= 4;
        this.zzf = j;
    }

    public final void m(long j) {
        this.zzc |= 8;
        this.zzg = j;
    }

    public final void n(long j) {
        this.zzc |= 16;
        this.zzh = j;
    }
}
