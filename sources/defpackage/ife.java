package defpackage;
public final class ife extends a1f {
    private static final ife zzf;
    private static volatile q9f zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        ?? a1fVar = new a1f();
        zzf = a1fVar;
        a1f.g(ife.class, a1fVar);
    }

    @Override
    public final Object d(int i) {
        q9f q9fVar;
        switch (age.a[i - 1]) {
            case 1:
                return new a1f();
            case 2:
                return new w0f(zzf);
            case 3:
                return new faf(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                q9f q9fVar2 = zzg;
                if (q9fVar2 == null) {
                    synchronized (ife.class) {
                        q9f q9fVar3 = zzg;
                        q9fVar = q9fVar3;
                        if (q9fVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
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
