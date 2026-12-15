package defpackage;
public final class mhe extends d3f {
    private static final mhe zzh;
    private static volatile tbf zzi;
    private int zzc;
    private tge zzd;
    private int zze;
    private dhe zzf;
    private sge zzg;

    static {
        ?? d3fVar = new d3f();
        zzh = d3fVar;
        d3f.g(mhe.class, d3fVar);
    }

    @Override
    public final Object d(int i) {
        tbf tbfVar;
        switch (cie.a[i - 1]) {
            case 1:
                return new d3f();
            case 2:
                return new z2f(zzh);
            case 3:
                return new icf(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                tbf tbfVar2 = zzi;
                if (tbfVar2 == null) {
                    synchronized (mhe.class) {
                        tbf tbfVar3 = zzi;
                        tbfVar = tbfVar3;
                        if (tbfVar3 == null) {
                            ?? obj = new Object();
                            zzi = obj;
                            tbfVar = obj;
                        }
                    }
                    return tbfVar;
                }
                return tbfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                xad.b();
                break;
        }
        return null;
    }
}
