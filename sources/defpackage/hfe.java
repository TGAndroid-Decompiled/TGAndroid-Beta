package defpackage;
public final class hfe extends j1f {
    private static final hfe zzj;
    private static volatile z9f zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        ?? j1fVar = new j1f();
        zzj = j1fVar;
        j1f.g(hfe.class, j1fVar);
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
                return new oaf(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", xge.f, "zze", xge.e, "zzf", xge.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                z9f z9fVar2 = zzk;
                if (z9fVar2 == null) {
                    synchronized (hfe.class) {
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
