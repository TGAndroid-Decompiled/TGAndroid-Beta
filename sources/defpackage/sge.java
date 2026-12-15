package defpackage;
public final class sge extends d3f {
    private static final sge zzg;
    private static volatile tbf zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        sge sgeVar = new sge();
        zzg = sgeVar;
        d3f.g(sge.class, sgeVar);
    }

    @Override
    public final Object d(int i) {
        tbf tbfVar;
        switch (cie.a[i - 1]) {
            case 1:
                return new sge();
            case 2:
                return new z2f(zzg);
            case 3:
                return new icf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", sie.h, "zze", sie.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                tbf tbfVar2 = zzh;
                if (tbfVar2 == null) {
                    synchronized (sge.class) {
                        tbf tbfVar3 = zzh;
                        tbfVar = tbfVar3;
                        if (tbfVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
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
