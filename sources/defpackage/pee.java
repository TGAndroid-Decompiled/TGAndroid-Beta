package defpackage;
public final class pee extends a1f {
    private static final h2f zzd = new pid((byte) 2);
    private static final pee zze;
    private static volatile q9f zzf;
    private m2f zzc = a1f.i();

    static {
        pee peeVar = new pee();
        zze = peeVar;
        a1f.g(pee.class, peeVar);
    }

    @Override
    public final Object d(int i) {
        q9f q9fVar;
        switch (age.a[i - 1]) {
            case 1:
                return new pee();
            case 2:
                return new w0f(zze);
            case 3:
                return new faf(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", qge.h});
            case 4:
                return zze;
            case 5:
                q9f q9fVar2 = zzf;
                if (q9fVar2 == null) {
                    synchronized (pee.class) {
                        q9f q9fVar3 = zzf;
                        q9fVar = q9fVar3;
                        if (q9fVar3 == null) {
                            ?? obj = new Object();
                            zzf = obj;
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
