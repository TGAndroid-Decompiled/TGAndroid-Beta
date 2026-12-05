package defpackage;
public final class aee extends l0f {
    private static final aee zzd;
    private static volatile a9f zze;
    private i2f zzc = r9f.d;

    static {
        aee aeeVar = new aee();
        zzd = aeeVar;
        l0f.g(aee.class, aeeVar);
    }

    @Override
    public final Object d(int i) {
        a9f a9fVar;
        switch (jfe.a[i - 1]) {
            case 1:
                return new aee();
            case 2:
                return new h0f(zzd);
            case 3:
                return new p9f(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", see.class});
            case 4:
                return zzd;
            case 5:
                a9f a9fVar2 = zze;
                if (a9fVar2 == null) {
                    synchronized (aee.class) {
                        a9f a9fVar3 = zze;
                        a9fVar = a9fVar3;
                        if (a9fVar3 == null) {
                            ?? obj = new Object();
                            zze = obj;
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
