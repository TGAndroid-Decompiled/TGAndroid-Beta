package defpackage;
public final class rge extends d3f {
    private static final k4f zzd = new skd((byte) 2);
    private static final rge zze;
    private static volatile tbf zzf;
    private p4f zzc = d3f.i();

    static {
        rge rgeVar = new rge();
        zze = rgeVar;
        d3f.g(rge.class, rgeVar);
    }

    @Override
    public final Object d(int i) {
        tbf tbfVar;
        switch (cie.a[i - 1]) {
            case 1:
                return new rge();
            case 2:
                return new z2f(zze);
            case 3:
                return new icf(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", sie.h});
            case 4:
                return zze;
            case 5:
                tbf tbfVar2 = zzf;
                if (tbfVar2 == null) {
                    synchronized (rge.class) {
                        tbf tbfVar3 = zzf;
                        tbfVar = tbfVar3;
                        if (tbfVar3 == null) {
                            ?? obj = new Object();
                            zzf = obj;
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
