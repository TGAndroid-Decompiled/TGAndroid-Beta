package defpackage;
public final class tge extends d3f {
    private static final tge zzd;
    private static volatile tbf zze;
    private a5f zzc = kcf.d;

    static {
        tge tgeVar = new tge();
        zzd = tgeVar;
        d3f.g(tge.class, tgeVar);
    }

    @Override
    public final Object d(int i) {
        tbf tbfVar;
        switch (cie.a[i - 1]) {
            case 1:
                return new tge();
            case 2:
                return new z2f(zzd);
            case 3:
                return new icf(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", lhe.class});
            case 4:
                return zzd;
            case 5:
                tbf tbfVar2 = zze;
                if (tbfVar2 == null) {
                    synchronized (tge.class) {
                        tbf tbfVar3 = zze;
                        tbfVar = tbfVar3;
                        if (tbfVar3 == null) {
                            ?? obj = new Object();
                            zze = obj;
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
