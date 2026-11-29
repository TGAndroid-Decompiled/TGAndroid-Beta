package defpackage;
public final class s9e extends nve {
    private static final s9e zzi;
    private static volatile d4f zzj;
    private int zzc;
    private int zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;

    static {
        ?? nveVar = new nve();
        zzi = nveVar;
        nve.g(s9e.class, nveVar);
    }

    public static r9e j() {
        return (r9e) ((jve) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        d4f d4fVar;
        switch (mae.a[i - 1]) {
            case 1:
                return new nve();
            case 2:
                return new jve(zzi);
            case 3:
                return new s4f(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0004\u0005ဂ\u0003", new Object[]{"zzc", "zzd", cbe.g, "zze", "zzf", "zzh", "zzg"});
            case 4:
                return zzi;
            case 5:
                d4f d4fVar2 = zzj;
                if (d4fVar2 == null) {
                    synchronized (s9e.class) {
                        d4f d4fVar3 = zzj;
                        d4fVar = d4fVar3;
                        if (d4fVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
                            d4fVar = obj;
                        }
                    }
                    return d4fVar;
                }
                return d4fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                w3d.b();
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
