package defpackage;
public final class bre extends odf {
    private static final wef zzd = new l2d((byte) 3);
    private static final bre zze;
    private static volatile dmf zzf;
    private aff zzc = odf.i();

    static {
        bre breVar = new bre();
        zze = breVar;
        odf.g(bre.class, breVar);
    }

    @Override
    public final Object d(int i) {
        dmf dmfVar;
        switch (mse.a[i - 1]) {
            case 1:
                return new bre();
            case 2:
                return new kdf(zze);
            case 3:
                return new smf(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", cte.h});
            case 4:
                return zze;
            case 5:
                dmf dmfVar2 = zzf;
                if (dmfVar2 == null) {
                    synchronized (bre.class) {
                        dmf dmfVar3 = zzf;
                        dmfVar = dmfVar3;
                        if (dmfVar3 == null) {
                            ?? obj = new Object();
                            zzf = obj;
                            dmfVar = obj;
                        }
                    }
                    return dmfVar;
                }
                return dmfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                hpd.a();
                break;
        }
        return null;
    }
}
