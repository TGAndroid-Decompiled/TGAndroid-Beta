package defpackage;
public final class tee extends l0f {
    private static final tee zzh;
    private static volatile a9f zzi;
    private int zzc;
    private aee zzd;
    private int zze;
    private kee zzf;
    private zde zzg;

    static {
        ?? l0fVar = new l0f();
        zzh = l0fVar;
        l0f.g(tee.class, l0fVar);
    }

    @Override
    public final Object d(int i) {
        a9f a9fVar;
        switch (jfe.a[i - 1]) {
            case 1:
                return new l0f();
            case 2:
                return new h0f(zzh);
            case 3:
                return new p9f(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                a9f a9fVar2 = zzi;
                if (a9fVar2 == null) {
                    synchronized (tee.class) {
                        a9f a9fVar3 = zzi;
                        a9fVar = a9fVar3;
                        if (a9fVar3 == null) {
                            ?? obj = new Object();
                            zzi = obj;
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
