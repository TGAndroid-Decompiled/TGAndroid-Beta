package defpackage;
public final class hfe extends a1f {
    private static final hfe zzj;
    private static volatile q9f zzk;
    private int zzc;
    private long zze;
    private nee zzf;
    private afe zzh;
    private pee zzi;
    private String zzd = "";
    private String zzg = "";

    static {
        hfe hfeVar = new hfe();
        zzj = hfeVar;
        a1f.g(hfe.class, hfeVar);
    }

    @Override
    public final Object d(int i) {
        q9f q9fVar;
        switch (age.a[i - 1]) {
            case 1:
                return new hfe();
            case 2:
                return new w0f(zzj);
            case 3:
                return new faf(zzj, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                q9f q9fVar2 = zzk;
                if (q9fVar2 == null) {
                    synchronized (hfe.class) {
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
