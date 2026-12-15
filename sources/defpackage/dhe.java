package defpackage;
public final class dhe extends d3f {
    private static final dhe zzj;
    private static volatile tbf zzk;
    private int zzc;
    private float zzd;
    private float zze;
    private float zzf;
    private float zzg;
    private float zzh;
    private float zzi;

    static {
        ?? d3fVar = new d3f();
        zzj = d3fVar;
        d3f.g(dhe.class, d3fVar);
    }

    @Override
    public final Object d(int i) {
        tbf tbfVar;
        switch (cie.a[i - 1]) {
            case 1:
                return new d3f();
            case 2:
                return new z2f(zzj);
            case 3:
                return new icf(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                tbf tbfVar2 = zzk;
                if (tbfVar2 == null) {
                    synchronized (dhe.class) {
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
