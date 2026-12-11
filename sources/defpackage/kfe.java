package defpackage;
public final class kfe extends a1f {
    private static final kfe zzh;
    private static volatile q9f zzi;
    private int zzc;
    private ree zzd;
    private int zze;
    private bfe zzf;
    private qee zzg;

    static {
        ?? a1fVar = new a1f();
        zzh = a1fVar;
        a1f.g(kfe.class, a1fVar);
    }

    @Override
    public final Object d(int i) {
        q9f q9fVar;
        switch (age.a[i - 1]) {
            case 1:
                return new a1f();
            case 2:
                return new w0f(zzh);
            case 3:
                return new faf(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                q9f q9fVar2 = zzi;
                if (q9fVar2 == null) {
                    synchronized (kfe.class) {
                        q9f q9fVar3 = zzi;
                        q9fVar = q9fVar3;
                        if (q9fVar3 == null) {
                            ?? obj = new Object();
                            zzi = obj;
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
}
