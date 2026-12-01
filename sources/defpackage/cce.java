package defpackage;
public final class cce extends xxe {
    private static final cce zzj;
    private static volatile m6f zzk;
    private int zzc;
    private long zze;
    private ibe zzf;
    private vbe zzh;
    private kbe zzi;
    private String zzd = "";
    private String zzg = "";

    static {
        cce cceVar = new cce();
        zzj = cceVar;
        xxe.g(cce.class, cceVar);
    }

    @Override
    public final Object d(int i) {
        m6f m6fVar;
        switch (vce.a[i - 1]) {
            case 1:
                return new cce();
            case 2:
                return new txe(zzj);
            case 3:
                return new b7f(zzj, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                m6f m6fVar2 = zzk;
                if (m6fVar2 == null) {
                    synchronized (cce.class) {
                        m6f m6fVar3 = zzk;
                        m6fVar = m6fVar3;
                        if (m6fVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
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
