package defpackage;
public final class dee extends p0f {
    private static final w1f zzd = new eid((byte) 2);
    private static final dee zze;
    private static volatile f9f zzf;
    private b2f zzc = p0f.i();

    static {
        dee deeVar = new dee();
        zze = deeVar;
        p0f.g(dee.class, deeVar);
    }

    @Override
    public final Object d(int i) {
        f9f f9fVar;
        switch (ofe.a[i - 1]) {
            case 1:
                return new dee();
            case 2:
                return new l0f(zze);
            case 3:
                return new u9f(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", ege.h});
            case 4:
                return zze;
            case 5:
                f9f f9fVar2 = zzf;
                if (f9fVar2 == null) {
                    synchronized (dee.class) {
                        f9f f9fVar3 = zzf;
                        f9fVar = f9fVar3;
                        if (f9fVar3 == null) {
                            ?? obj = new Object();
                            zzf = obj;
                            f9fVar = obj;
                        }
                    }
                    return f9fVar;
                }
                return f9fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                i8d.b();
                break;
        }
        return null;
    }
}
