package defpackage;
public final class kbe extends xxe {
    private static final eze zzd = new lfd((byte) 2);
    private static final kbe zze;
    private static volatile m6f zzf;
    private jze zzc = xxe.i();

    static {
        kbe kbeVar = new kbe();
        zze = kbeVar;
        xxe.g(kbe.class, kbeVar);
    }

    @Override
    public final Object d(int i) {
        m6f m6fVar;
        switch (vce.a[i - 1]) {
            case 1:
                return new kbe();
            case 2:
                return new txe(zze);
            case 3:
                return new b7f(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", lde.h});
            case 4:
                return zze;
            case 5:
                m6f m6fVar2 = zzf;
                if (m6fVar2 == null) {
                    synchronized (kbe.class) {
                        m6f m6fVar3 = zzf;
                        m6fVar = m6fVar3;
                        if (m6fVar3 == null) {
                            ?? obj = new Object();
                            zzf = obj;
                            m6fVar = obj;
                        }
                    }
                    return m6fVar;
                }
                return m6fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                u5d.b();
                break;
        }
        return null;
    }
}
