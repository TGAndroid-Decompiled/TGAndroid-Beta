package defpackage;
public final class hge extends t2f {
    private static final a4f zzd = new jkd((byte) 2);
    private static final hge zze;
    private static volatile jbf zzf;
    private f4f zzc = t2f.i();

    static {
        hge hgeVar = new hge();
        zze = hgeVar;
        t2f.g(hge.class, hgeVar);
    }

    @Override
    public final Object d(int i) {
        jbf jbfVar;
        switch (she.a[i - 1]) {
            case 1:
                return new hge();
            case 2:
                return new p2f(zze);
            case 3:
                return new ybf(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", iie.h});
            case 4:
                return zze;
            case 5:
                jbf jbfVar2 = zzf;
                if (jbfVar2 == null) {
                    synchronized (hge.class) {
                        jbf jbfVar3 = zzf;
                        jbfVar = jbfVar3;
                        if (jbfVar3 == null) {
                            ?? obj = new Object();
                            zzf = obj;
                            jbfVar = obj;
                        }
                    }
                    return jbfVar;
                }
                return jbfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                oad.b();
                break;
        }
        return null;
    }
}
