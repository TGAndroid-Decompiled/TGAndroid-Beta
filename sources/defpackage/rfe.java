package defpackage;
public final class rfe extends j1f {
    private static final rfe zzh;
    private static volatile z9f zzi;
    private int zzc;
    private yee zzd;
    private int zze;
    private ife zzf;
    private xee zzg;

    static {
        ?? j1fVar = new j1f();
        zzh = j1fVar;
        j1f.g(rfe.class, j1fVar);
    }

    @Override
    public final Object d(int i) {
        z9f z9fVar;
        switch (hge.a[i - 1]) {
            case 1:
                return new j1f();
            case 2:
                return new f1f(zzh);
            case 3:
                return new oaf(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                z9f z9fVar2 = zzi;
                if (z9fVar2 == null) {
                    synchronized (rfe.class) {
                        z9f z9fVar3 = zzi;
                        z9fVar = z9fVar3;
                        if (z9fVar3 == null) {
                            ?? obj = new Object();
                            zzi = obj;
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
