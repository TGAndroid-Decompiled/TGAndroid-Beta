package defpackage;
public final class jhe extends d3f {
    private static final jhe zzj;
    private static volatile tbf zzk;
    private int zzc;
    private long zze;
    private pge zzf;
    private che zzh;
    private rge zzi;
    private String zzd = "";
    private String zzg = "";

    static {
        jhe jheVar = new jhe();
        zzj = jheVar;
        d3f.g(jhe.class, jheVar);
    }

    @Override
    public final Object d(int i) {
        tbf tbfVar;
        switch (cie.a[i - 1]) {
            case 1:
                return new jhe();
            case 2:
                return new z2f(zzj);
            case 3:
                return new icf(zzj, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                tbf tbfVar2 = zzk;
                if (tbfVar2 == null) {
                    synchronized (jhe.class) {
                        tbf tbfVar3 = zzk;
                        tbfVar = tbfVar3;
                        if (tbfVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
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
