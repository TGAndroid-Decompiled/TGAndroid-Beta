package defpackage;
public final class jce extends vye {
    private static final c0f zzd = new kgd((byte) 2);
    private static final jce zze;
    private static volatile l7f zzf;
    private h0f zzc = vye.i();

    static {
        jce jceVar = new jce();
        zze = jceVar;
        vye.g(jce.class, jceVar);
    }

    @Override
    public final Object d(int i) {
        l7f l7fVar;
        switch (ude.a[i - 1]) {
            case 1:
                return new jce();
            case 2:
                return new rye(zze);
            case 3:
                return new a8f(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", kee.h});
            case 4:
                return zze;
            case 5:
                l7f l7fVar2 = zzf;
                if (l7fVar2 == null) {
                    synchronized (jce.class) {
                        l7f l7fVar3 = zzf;
                        l7fVar = l7fVar3;
                        if (l7fVar3 == null) {
                            ?? obj = new Object();
                            zzf = obj;
                            l7fVar = obj;
                        }
                    }
                    return l7fVar;
                }
                return l7fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                h7d.b();
                break;
        }
        return null;
    }
}
