package defpackage;
public final class e9e extends bve {
    private static final e9e zzi;
    private static volatile r3f zzj;
    private int zzc;
    private int zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;

    static {
        ?? bveVar = new bve();
        zzi = bveVar;
        bve.g(e9e.class, bveVar);
    }

    public static d9e j() {
        return (d9e) ((xue) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        r3f r3fVar;
        switch (y9e.a[i - 1]) {
            case 1:
                return new bve();
            case 2:
                return new xue(zzi);
            case 3:
                return new g4f(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0004\u0005ဂ\u0003", new Object[]{"zzc", "zzd", oae.g, "zze", "zzf", "zzh", "zzg"});
            case 4:
                return zzi;
            case 5:
                r3f r3fVar2 = zzj;
                if (r3fVar2 == null) {
                    synchronized (e9e.class) {
                        r3f r3fVar3 = zzj;
                        r3fVar = r3fVar3;
                        if (r3fVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
                            r3fVar = obj;
                        }
                    }
                    return r3fVar;
                }
                return r3fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                m6d.a();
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
