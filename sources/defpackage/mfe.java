package defpackage;
public final class mfe extends a1f {
    private static final mfe zzi;
    private static volatile q9f zzj;
    private int zzc;
    private tee zzd;
    private hfe zze;
    private dfe zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? a1fVar = new a1f();
        zzi = a1fVar;
        a1f.g(mfe.class, a1fVar);
    }

    public static lfe k() {
        return (lfe) ((w0f) zzi.d(5));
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
                return new faf(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                q9f q9fVar2 = zzj;
                if (q9fVar2 == null) {
                    synchronized (mfe.class) {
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

    public final void j(dfe dfeVar) {
        this.zzf = dfeVar;
        this.zzc |= 4;
    }
}
