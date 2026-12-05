package defpackage;
public final class jee extends l0f {
    private static final jee zzj;
    private static volatile a9f zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        ?? l0fVar = new l0f();
        zzj = l0fVar;
        l0f.g(jee.class, l0fVar);
    }

    @Override
    public final Object d(int i) {
        a9f a9fVar;
        switch (jfe.a[i - 1]) {
            case 1:
                return new l0f();
            case 2:
                return new h0f(zzj);
            case 3:
                return new p9f(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", zfe.f, "zze", zfe.e, "zzf", zfe.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                a9f a9fVar2 = zzk;
                if (a9fVar2 == null) {
                    synchronized (jee.class) {
                        a9f a9fVar3 = zzk;
                        a9fVar = a9fVar3;
                        if (a9fVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
                            a9fVar = obj;
                        }
                    }
                    return a9fVar;
                }
                return a9fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                b8d.b();
                break;
        }
        return null;
    }
}
