package defpackage;
public final class h9e extends bve {
    private static final h9e zzf;
    private static volatile r3f zzg;
    private int zzc;
    private int zzd;
    private int zze;

    static {
        ?? bveVar = new bve();
        zzf = bveVar;
        bve.g(h9e.class, bveVar);
    }

    @Override
    public final Object d(int i) {
        r3f r3fVar;
        switch (y9e.a[i - 1]) {
            case 1:
                return new bve();
            case 2:
                return new xue(zzf);
            case 3:
                return new g4f(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                r3f r3fVar2 = zzg;
                if (r3fVar2 == null) {
                    synchronized (h9e.class) {
                        r3f r3fVar3 = zzg;
                        r3fVar = r3fVar3;
                        if (r3fVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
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
