package defpackage;
public final class nfe extends j1f {
    private static final nfe zzi;
    private static volatile z9f zzj;
    private int zzc;
    private int zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;

    static {
        ?? j1fVar = new j1f();
        zzi = j1fVar;
        j1f.g(nfe.class, j1fVar);
    }

    public static mfe j() {
        return (mfe) ((f1f) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        z9f z9fVar;
        switch (hge.a[i - 1]) {
            case 1:
                return new j1f();
            case 2:
                return new f1f(zzi);
            case 3:
                return new oaf(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0004\u0005ဂ\u0003", new Object[]{"zzc", "zzd", xge.g, "zze", "zzf", "zzh", "zzg"});
            case 4:
                return zzi;
            case 5:
                z9f z9fVar2 = zzj;
                if (z9fVar2 == null) {
                    synchronized (nfe.class) {
                        z9f z9fVar3 = zzj;
                        z9fVar = z9fVar3;
                        if (z9fVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
                            z9fVar = obj;
                        }
                    }
                    return z9fVar;
                }
                return z9fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                c9d.b();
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
