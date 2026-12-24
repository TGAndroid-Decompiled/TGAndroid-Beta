package defpackage;
public final class ute extends bgf {
    private static final ute zzl;
    private static volatile qof zzm;
    private int zzc;
    private boolean zze;
    private int zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private boolean zzk;
    private String zzd = "";
    private String zzj = "";

    static {
        ute uteVar = new ute();
        zzl = uteVar;
        bgf.g(ute.class, uteVar);
    }

    @Override
    public final Object d(int i) {
        qof qofVar;
        switch (bve.a[i - 1]) {
            case 1:
                return new ute();
            case 2:
                return new xff(zzl);
            case 3:
                return new fpf(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဌ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဈ\u0006\bဇ\u0007", new Object[]{"zzc", "zzd", "zze", "zzf", rve.b, "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzl;
            case 5:
                qof qofVar2 = zzm;
                if (qofVar2 == null) {
                    synchronized (ute.class) {
                        qof qofVar3 = zzm;
                        qofVar = qofVar3;
                        if (qofVar3 == null) {
                            ?? obj = new Object();
                            zzm = obj;
                            qofVar = obj;
                        }
                    }
                    return qofVar;
                }
                return qofVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                uod.b();
                break;
        }
        return null;
    }
}
