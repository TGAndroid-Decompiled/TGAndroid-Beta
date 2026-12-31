package defpackage;
public final class dfh extends w0i {
    private static final dfh zzi;
    private static volatile m9i zzj;
    private int zzc;
    private int zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;

    static {
        ?? w0iVar = new w0i();
        zzi = w0iVar;
        w0i.g(dfh.class, w0iVar);
    }

    public static cfh j() {
        return (cfh) ((s0i) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        m9i m9iVar;
        switch (xfh.a[i - 1]) {
            case 1:
                return new w0i();
            case 2:
                return new s0i(zzi);
            case 3:
                return new bai(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0004\u0005ဂ\u0003", new Object[]{"zzc", "zzd", ngh.g, "zze", "zzf", "zzh", "zzg"});
            case 4:
                return zzi;
            case 5:
                m9i m9iVar2 = zzj;
                if (m9iVar2 == null) {
                    synchronized (dfh.class) {
                        m9i m9iVar3 = zzj;
                        m9iVar = m9iVar3;
                        if (m9iVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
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

    public final void k(long j) {
        this.zzc |= 2;
        this.zze = j;
    }

    public final void l(long j) {
        this.zzc |= 4;
        this.zzf = j;
    }

    public final void m(long j) {
        this.zzc |= 8;
        this.zzg = j;
    }

    public final void n(long j) {
        this.zzc |= 16;
        this.zzh = j;
    }
}
