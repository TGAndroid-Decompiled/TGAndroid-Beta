package defpackage;
public final class dre extends odf {
    private static final dre zzd;
    private static volatile dmf zze;
    private lff zzc = umf.d;

    static {
        dre dreVar = new dre();
        zzd = dreVar;
        odf.g(dre.class, dreVar);
    }

    @Override
    public final Object d(int i) {
        dmf dmfVar;
        switch (mse.a[i - 1]) {
            case 1:
                return new dre();
            case 2:
                return new kdf(zzd);
            case 3:
                return new smf(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", vre.class});
            case 4:
                return zzd;
            case 5:
                dmf dmfVar2 = zze;
                if (dmfVar2 == null) {
                    synchronized (dre.class) {
                        dmf dmfVar3 = zze;
                        dmfVar = dmfVar3;
                        if (dmfVar3 == null) {
                            ?? obj = new Object();
                            zze = obj;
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
