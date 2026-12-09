package defpackage;
public final class afe extends j1f {
    private static final afe zzl;
    private static volatile z9f zzm;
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
        afe afeVar = new afe();
        zzl = afeVar;
        j1f.g(afe.class, afeVar);
    }

    @Override
    public final Object d(int i) {
        z9f z9fVar;
        switch (hge.a[i - 1]) {
            case 1:
                return new afe();
            case 2:
                return new f1f(zzl);
            case 3:
                return new oaf(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဌ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဈ\u0006\bဇ\u0007", new Object[]{"zzc", "zzd", "zze", "zzf", xge.b, "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzl;
            case 5:
                z9f z9fVar2 = zzm;
                if (z9fVar2 == null) {
                    synchronized (afe.class) {
                        z9f z9fVar3 = zzm;
                        z9fVar = z9fVar3;
                        if (z9fVar3 == null) {
                            ?? obj = new Object();
                            zzm = obj;
                            z9fVar = obj;
                        }
                    }
                    return z9fVar;
                }
                return z9fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                c9d.b();
                break;
        }
        return null;
    }
}
