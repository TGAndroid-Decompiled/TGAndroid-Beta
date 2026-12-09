package defpackage;
public final class ife extends j1f {
    private static final ife zzj;
    private static volatile z9f zzk;
    private int zzc;
    private float zzd;
    private float zze;
    private float zzf;
    private float zzg;
    private float zzh;
    private float zzi;

    static {
        ?? j1fVar = new j1f();
        zzj = j1fVar;
        j1f.g(ife.class, j1fVar);
    }

    @Override
    public final Object d(int i) {
        z9f z9fVar;
        switch (hge.a[i - 1]) {
            case 1:
                return new j1f();
            case 2:
                return new f1f(zzj);
            case 3:
                return new oaf(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                z9f z9fVar2 = zzk;
                if (z9fVar2 == null) {
                    synchronized (ife.class) {
                        z9f z9fVar3 = zzk;
                        z9fVar = z9fVar3;
                        if (z9fVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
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
}
