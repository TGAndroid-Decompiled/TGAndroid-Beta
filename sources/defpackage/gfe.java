package defpackage;
public final class gfe extends a1f {
    private static final gfe zzi;
    private static volatile q9f zzj;
    private int zzc;
    private int zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;

    static {
        ?? a1fVar = new a1f();
        zzi = a1fVar;
        a1f.g(gfe.class, a1fVar);
    }

    public static ffe j() {
        return (ffe) ((w0f) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        q9f q9fVar;
        switch (age.a[i - 1]) {
            case 1:
                return new a1f();
            case 2:
                return new w0f(zzi);
            case 3:
                return new faf(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0004\u0005ဂ\u0003", new Object[]{"zzc", "zzd", qge.g, "zze", "zzf", "zzh", "zzg"});
            case 4:
                return zzi;
            case 5:
                q9f q9fVar2 = zzj;
                if (q9fVar2 == null) {
                    synchronized (gfe.class) {
                        q9f q9fVar3 = zzj;
                        q9fVar = q9fVar3;
                        if (q9fVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
                            q9fVar = obj;
                        }
                    }
                    return q9fVar;
                }
                return q9fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                t8d.b();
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
