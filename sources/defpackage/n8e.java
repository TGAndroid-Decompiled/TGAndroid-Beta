package defpackage;
public final class n8e extends bve {
    private static final iwe zzd = new pcd((byte) 2);
    private static final n8e zze;
    private static volatile r3f zzf;
    private nwe zzc = bve.i();

    static {
        n8e n8eVar = new n8e();
        zze = n8eVar;
        bve.g(n8e.class, n8eVar);
    }

    @Override
    public final Object d(int i) {
        r3f r3fVar;
        switch (y9e.a[i - 1]) {
            case 1:
                return new n8e();
            case 2:
                return new xue(zze);
            case 3:
                return new g4f(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", oae.h});
            case 4:
                return zze;
            case 5:
                r3f r3fVar2 = zzf;
                if (r3fVar2 == null) {
                    synchronized (n8e.class) {
                        r3f r3fVar3 = zzf;
                        r3fVar = r3fVar3;
                        if (r3fVar3 == null) {
                            ?? obj = new Object();
                            zzf = obj;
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
