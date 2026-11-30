package defpackage;
public final class p8e extends bve {
    private static final p8e zzd;
    private static volatile r3f zze;
    private ywe zzc = i4f.d;

    static {
        p8e p8eVar = new p8e();
        zzd = p8eVar;
        bve.g(p8e.class, p8eVar);
    }

    @Override
    public final Object d(int i) {
        r3f r3fVar;
        switch (y9e.a[i - 1]) {
            case 1:
                return new p8e();
            case 2:
                return new xue(zzd);
            case 3:
                return new g4f(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", h9e.class});
            case 4:
                return zzd;
            case 5:
                r3f r3fVar2 = zze;
                if (r3fVar2 == null) {
                    synchronized (p8e.class) {
                        r3f r3fVar3 = zze;
                        r3fVar = r3fVar3;
                        if (r3fVar3 == null) {
                            ?? obj = new Object();
                            zze = obj;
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
