package defpackage;
public final class tre extends odf {
    private static final tre zzj;
    private static volatile dmf zzk;
    private int zzc;
    private long zze;
    private zqe zzf;
    private mre zzh;
    private bre zzi;
    private String zzd = "";
    private String zzg = "";

    static {
        tre treVar = new tre();
        zzj = treVar;
        odf.g(tre.class, treVar);
    }

    @Override
    public final Object d(int i) {
        dmf dmfVar;
        switch (mse.a[i - 1]) {
            case 1:
                return new tre();
            case 2:
                return new kdf(zzj);
            case 3:
                return new smf(zzj, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                dmf dmfVar2 = zzk;
                if (dmfVar2 == null) {
                    synchronized (tre.class) {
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
