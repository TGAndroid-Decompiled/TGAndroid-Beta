package defpackage;
public final class obe extends xxe {
    private static final obe zzl;
    private static volatile m6f zzm;
    private int zzc;
    private boolean zze;
    private int zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private boolean zzk;
    private String zzd = "";
    private String zzj = "";

    static {
        obe obeVar = new obe();
        zzl = obeVar;
        xxe.g(obe.class, obeVar);
    }

    @Override
    public final Object d(int i) {
        m6f m6fVar;
        switch (vce.a[i - 1]) {
            case 1:
                return new obe();
            case 2:
                return new txe(zzl);
            case 3:
                return new b7f(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဌ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဈ\u0006\bဇ\u0007", new Object[]{"zzc", "zzd", "zze", "zzf", lde.b, "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzl;
            case 5:
                m6f m6fVar2 = zzm;
                if (m6fVar2 == null) {
                    synchronized (obe.class) {
                        m6f m6fVar3 = zzm;
                        m6fVar = m6fVar3;
                        if (m6fVar3 == null) {
                            ?? obj = new Object();
                            zzm = obj;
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
