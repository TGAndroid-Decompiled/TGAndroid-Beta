package defpackage;
public final class ree extends l0f {
    private static final ree zzf;
    private static volatile a9f zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        ?? l0fVar = new l0f();
        zzf = l0fVar;
        l0f.g(ree.class, l0fVar);
    }

    @Override
    public final Object d(int i) {
        a9f a9fVar;
        switch (jfe.a[i - 1]) {
            case 1:
                return new l0f();
            case 2:
                return new h0f(zzf);
            case 3:
                return new p9f(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                a9f a9fVar2 = zzg;
                if (a9fVar2 == null) {
                    synchronized (ree.class) {
                        a9f a9fVar3 = zzg;
                        a9fVar = a9fVar3;
                        if (a9fVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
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
