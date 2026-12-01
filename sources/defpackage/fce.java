package defpackage;
public final class fce extends xxe {
    private static final fce zzh;
    private static volatile m6f zzi;
    private int zzc;
    private mbe zzd;
    private int zze;
    private wbe zzf;
    private lbe zzg;

    static {
        ?? xxeVar = new xxe();
        zzh = xxeVar;
        xxe.g(fce.class, xxeVar);
    }

    @Override
    public final Object d(int i) {
        m6f m6fVar;
        switch (vce.a[i - 1]) {
            case 1:
                return new xxe();
            case 2:
                return new txe(zzh);
            case 3:
                return new b7f(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                m6f m6fVar2 = zzi;
                if (m6fVar2 == null) {
                    synchronized (fce.class) {
                        m6f m6fVar3 = zzi;
                        m6fVar = m6fVar3;
                        if (m6fVar3 == null) {
                            ?? obj = new Object();
                            zzi = obj;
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
