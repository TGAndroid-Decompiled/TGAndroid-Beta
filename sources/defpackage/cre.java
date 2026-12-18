package defpackage;
public final class cre extends odf {
    private static final cre zzg;
    private static volatile dmf zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        cre creVar = new cre();
        zzg = creVar;
        odf.g(cre.class, creVar);
    }

    @Override
    public final Object d(int i) {
        dmf dmfVar;
        switch (mse.a[i - 1]) {
            case 1:
                return new cre();
            case 2:
                return new kdf(zzg);
            case 3:
                return new smf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", cte.h, "zze", cte.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                dmf dmfVar2 = zzh;
                if (dmfVar2 == null) {
                    synchronized (cre.class) {
                        dmf dmfVar3 = zzh;
                        dmfVar = dmfVar3;
                        if (dmfVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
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
