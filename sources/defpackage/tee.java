package defpackage;
public final class tee extends a1f {
    private static final tee zzl;
    private static volatile q9f zzm;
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
        tee teeVar = new tee();
        zzl = teeVar;
        a1f.g(tee.class, teeVar);
    }

    @Override
    public final Object d(int i) {
        q9f q9fVar;
        switch (age.a[i - 1]) {
            case 1:
                return new tee();
            case 2:
                return new w0f(zzl);
            case 3:
                return new faf(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဌ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဈ\u0006\bဇ\u0007", new Object[]{"zzc", "zzd", "zze", "zzf", qge.b, "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzl;
            case 5:
                q9f q9fVar2 = zzm;
                if (q9fVar2 == null) {
                    synchronized (tee.class) {
                        q9f q9fVar3 = zzm;
                        q9fVar = q9fVar3;
                        if (q9fVar3 == null) {
                            ?? obj = new Object();
                            zzm = obj;
                            q9fVar = obj;
                        }
                    }
                    return q9fVar;
                }
                return q9fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                t8d.b();
                break;
        }
        return null;
    }
}
