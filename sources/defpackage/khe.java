package defpackage;
public final class khe extends d3f {
    private static final khe zzf;
    private static volatile tbf zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        ?? d3fVar = new d3f();
        zzf = d3fVar;
        d3f.g(khe.class, d3fVar);
    }

    @Override
    public final Object d(int i) {
        tbf tbfVar;
        switch (cie.a[i - 1]) {
            case 1:
                return new d3f();
            case 2:
                return new z2f(zzf);
            case 3:
                return new icf(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                tbf tbfVar2 = zzg;
                if (tbfVar2 == null) {
                    synchronized (khe.class) {
                        tbf tbfVar3 = zzg;
                        tbfVar = tbfVar3;
                        if (tbfVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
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
