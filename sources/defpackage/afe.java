package defpackage;
public final class afe extends a1f {
    private static final afe zzj;
    private static volatile q9f zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        ?? a1fVar = new a1f();
        zzj = a1fVar;
        a1f.g(afe.class, a1fVar);
    }

    @Override
    public final Object d(int i) {
        q9f q9fVar;
        switch (age.a[i - 1]) {
            case 1:
                return new a1f();
            case 2:
                return new w0f(zzj);
            case 3:
                return new faf(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", qge.f, "zze", qge.e, "zzf", qge.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                q9f q9fVar2 = zzk;
                if (q9fVar2 == null) {
                    synchronized (afe.class) {
                        q9f q9fVar3 = zzk;
                        q9fVar = q9fVar3;
                        if (q9fVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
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
