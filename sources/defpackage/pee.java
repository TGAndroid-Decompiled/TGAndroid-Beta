package defpackage;
public final class pee extends p0f {
    private static final pee zzj;
    private static volatile f9f zzk;
    private int zzc;
    private float zzd;
    private float zze;
    private float zzf;
    private float zzg;
    private float zzh;
    private float zzi;

    static {
        ?? p0fVar = new p0f();
        zzj = p0fVar;
        p0f.g(pee.class, p0fVar);
    }

    @Override
    public final Object d(int i) {
        f9f f9fVar;
        switch (ofe.a[i - 1]) {
            case 1:
                return new p0f();
            case 2:
                return new l0f(zzj);
            case 3:
                return new u9f(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                f9f f9fVar2 = zzk;
                if (f9fVar2 == null) {
                    synchronized (pee.class) {
                        f9f f9fVar3 = zzk;
                        f9fVar = f9fVar3;
                        if (f9fVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
                            f9fVar = obj;
                        }
                    }
                    return f9fVar;
                }
                return f9fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                i8d.b();
                break;
        }
        return null;
    }
}
