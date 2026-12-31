package defpackage;
public final class hfh extends w0i {
    private static final hfh zzh;
    private static volatile m9i zzi;
    private int zzc;
    private oeh zzd;
    private int zze;
    private yeh zzf;
    private neh zzg;

    static {
        ?? w0iVar = new w0i();
        zzh = w0iVar;
        w0i.g(hfh.class, w0iVar);
    }

    @Override
    public final Object d(int i) {
        m9i m9iVar;
        switch (xfh.a[i - 1]) {
            case 1:
                return new w0i();
            case 2:
                return new s0i(zzh);
            case 3:
                return new bai(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                m9i m9iVar2 = zzi;
                if (m9iVar2 == null) {
                    synchronized (hfh.class) {
                        m9i m9iVar3 = zzi;
                        m9iVar = m9iVar3;
                        if (m9iVar3 == null) {
                            ?? obj = new Object();
                            zzi = obj;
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
