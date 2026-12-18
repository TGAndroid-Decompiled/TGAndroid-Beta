package defpackage;
public final class mre extends odf {
    private static final mre zzj;
    private static volatile dmf zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        ?? odfVar = new odf();
        zzj = odfVar;
        odf.g(mre.class, odfVar);
    }

    @Override
    public final Object d(int i) {
        dmf dmfVar;
        switch (mse.a[i - 1]) {
            case 1:
                return new odf();
            case 2:
                return new kdf(zzj);
            case 3:
                return new smf(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", cte.f, "zze", cte.e, "zzf", cte.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                dmf dmfVar2 = zzk;
                if (dmfVar2 == null) {
                    synchronized (mre.class) {
                        dmf dmfVar3 = zzk;
                        dmfVar = dmfVar3;
                        if (dmfVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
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
