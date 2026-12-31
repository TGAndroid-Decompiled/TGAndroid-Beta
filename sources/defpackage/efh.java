package defpackage;
public final class efh extends w0i {
    private static final efh zzj;
    private static volatile m9i zzk;
    private int zzc;
    private long zze;
    private keh zzf;
    private xeh zzh;
    private meh zzi;
    private String zzd = "";
    private String zzg = "";

    static {
        efh efhVar = new efh();
        zzj = efhVar;
        w0i.g(efh.class, efhVar);
    }

    @Override
    public final Object d(int i) {
        m9i m9iVar;
        switch (xfh.a[i - 1]) {
            case 1:
                return new efh();
            case 2:
                return new s0i(zzj);
            case 3:
                return new bai(zzj, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                m9i m9iVar2 = zzk;
                if (m9iVar2 == null) {
                    synchronized (efh.class) {
                        m9i m9iVar3 = zzk;
                        m9iVar = m9iVar3;
                        if (m9iVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
                            m9iVar = obj;
                        }
                    }
                    return m9iVar;
                }
                return m9iVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                scg.a();
                break;
        }
        return null;
    }
}
