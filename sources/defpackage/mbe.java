package defpackage;
public final class mbe extends xxe {
    private static final mbe zzd;
    private static volatile m6f zze;
    private uze zzc = d7f.d;

    static {
        mbe mbeVar = new mbe();
        zzd = mbeVar;
        xxe.g(mbe.class, mbeVar);
    }

    @Override
    public final Object d(int i) {
        m6f m6fVar;
        switch (vce.a[i - 1]) {
            case 1:
                return new mbe();
            case 2:
                return new txe(zzd);
            case 3:
                return new b7f(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", ece.class});
            case 4:
                return zzd;
            case 5:
                m6f m6fVar2 = zze;
                if (m6fVar2 == null) {
                    synchronized (mbe.class) {
                        m6f m6fVar3 = zze;
                        m6fVar = m6fVar3;
                        if (m6fVar3 == null) {
                            ?? obj = new Object();
                            zze = obj;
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
