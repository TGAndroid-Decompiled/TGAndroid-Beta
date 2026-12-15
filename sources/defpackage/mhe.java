package defpackage;
public final class mhe extends h3f {
    private static final mhe zzi;
    private static volatile xbf zzj;
    private int zzc;
    private int zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;

    static {
        ?? h3fVar = new h3f();
        zzi = h3fVar;
        h3f.g(mhe.class, h3fVar);
    }

    public static lhe j() {
        return (lhe) ((d3f) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        xbf xbfVar;
        switch (gie.a[i - 1]) {
            case 1:
                return new h3f();
            case 2:
                return new d3f(zzi);
            case 3:
                return new mcf(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0004\u0005ဂ\u0003", new Object[]{"zzc", "zzd", wie.g, "zze", "zzf", "zzh", "zzg"});
            case 4:
                return zzi;
            case 5:
                xbf xbfVar2 = zzj;
                if (xbfVar2 == null) {
                    synchronized (mhe.class) {
                        xbf xbfVar3 = zzj;
                        xbfVar = xbfVar3;
                        if (xbfVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
                            xbfVar = obj;
                        }
                    }
                    return xbfVar;
                }
                return xbfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                bbd.b();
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
