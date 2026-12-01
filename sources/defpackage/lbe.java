package defpackage;
public final class lbe extends xxe {
    private static final lbe zzg;
    private static volatile m6f zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        lbe lbeVar = new lbe();
        zzg = lbeVar;
        xxe.g(lbe.class, lbeVar);
    }

    @Override
    public final Object d(int i) {
        m6f m6fVar;
        switch (vce.a[i - 1]) {
            case 1:
                return new lbe();
            case 2:
                return new txe(zzg);
            case 3:
                return new b7f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", lde.h, "zze", lde.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                m6f m6fVar2 = zzh;
                if (m6fVar2 == null) {
                    synchronized (lbe.class) {
                        m6f m6fVar3 = zzh;
                        m6fVar = m6fVar3;
                        if (m6fVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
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
