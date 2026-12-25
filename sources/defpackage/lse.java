package defpackage;
public final class lse extends sef {
    private static final lse zzl;
    private static volatile hnf zzm;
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
        lse lseVar = new lse();
        zzl = lseVar;
        sef.g(lse.class, lseVar);
    }

    @Override
    public final Object d(int i) {
        hnf hnfVar;
        switch (ste.a[i - 1]) {
            case 1:
                return new lse();
            case 2:
                return new oef(zzl);
            case 3:
                return new wnf(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဌ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဈ\u0006\bဇ\u0007", new Object[]{"zzc", "zzd", "zze", "zzf", iue.b, "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzl;
            case 5:
                hnf hnfVar2 = zzm;
                if (hnfVar2 == null) {
                    synchronized (lse.class) {
                        hnf hnfVar3 = zzm;
                        hnfVar = hnfVar3;
                        if (hnfVar3 == null) {
                            ?? obj = new Object();
                            zzm = obj;
                            hnfVar = obj;
                        }
                    }
                    return hnfVar;
                }
                return hnfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                pod.b();
                break;
        }
        return null;
    }
}
