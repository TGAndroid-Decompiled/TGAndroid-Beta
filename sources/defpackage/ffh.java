package defpackage;
public final class ffh extends w0i {
    private static final ffh zzf;
    private static volatile m9i zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        ?? w0iVar = new w0i();
        zzf = w0iVar;
        w0i.g(ffh.class, w0iVar);
    }

    @Override
    public final Object d(int i) {
        m9i m9iVar;
        switch (xfh.a[i - 1]) {
            case 1:
                return new w0i();
            case 2:
                return new s0i(zzf);
            case 3:
                return new bai(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                m9i m9iVar2 = zzg;
                if (m9iVar2 == null) {
                    synchronized (ffh.class) {
                        m9i m9iVar3 = zzg;
                        m9iVar = m9iVar3;
                        if (m9iVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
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
