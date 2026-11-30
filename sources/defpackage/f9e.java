package defpackage;
public final class f9e extends bve {
    private static final f9e zzj;
    private static volatile r3f zzk;
    private int zzc;
    private long zze;
    private l8e zzf;
    private y8e zzh;
    private n8e zzi;
    private String zzd = "";
    private String zzg = "";

    static {
        f9e f9eVar = new f9e();
        zzj = f9eVar;
        bve.g(f9e.class, f9eVar);
    }

    @Override
    public final Object d(int i) {
        r3f r3fVar;
        switch (y9e.a[i - 1]) {
            case 1:
                return new f9e();
            case 2:
                return new xue(zzj);
            case 3:
                return new g4f(zzj, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                r3f r3fVar2 = zzk;
                if (r3fVar2 == null) {
                    synchronized (f9e.class) {
                        r3f r3fVar3 = zzk;
                        r3fVar = r3fVar3;
                        if (r3fVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
                            r3fVar = obj;
                        }
                    }
                    return r3fVar;
                }
                return r3fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                m6d.a();
                break;
        }
        return null;
    }
}
