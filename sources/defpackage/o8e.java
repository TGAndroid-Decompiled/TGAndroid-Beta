package defpackage;
public final class o8e extends bve {
    private static final o8e zzg;
    private static volatile r3f zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        o8e o8eVar = new o8e();
        zzg = o8eVar;
        bve.g(o8e.class, o8eVar);
    }

    @Override
    public final Object d(int i) {
        r3f r3fVar;
        switch (y9e.a[i - 1]) {
            case 1:
                return new o8e();
            case 2:
                return new xue(zzg);
            case 3:
                return new g4f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", oae.h, "zze", oae.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                r3f r3fVar2 = zzh;
                if (r3fVar2 == null) {
                    synchronized (o8e.class) {
                        r3f r3fVar3 = zzh;
                        r3fVar = r3fVar3;
                        if (r3fVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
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
