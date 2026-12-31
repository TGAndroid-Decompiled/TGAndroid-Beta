package defpackage;
public final class jfh extends w0i {
    private static final jfh zzi;
    private static volatile m9i zzj;
    private int zzc;
    private qeh zzd;
    private efh zze;
    private afh zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? w0iVar = new w0i();
        zzi = w0iVar;
        w0i.g(jfh.class, w0iVar);
    }

    public static ifh k() {
        return (ifh) ((s0i) zzi.d(5));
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
                return new bai(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                m9i m9iVar2 = zzj;
                if (m9iVar2 == null) {
                    synchronized (jfh.class) {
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

    public final void j(afh afhVar) {
        this.zzf = afhVar;
        this.zzc |= 4;
    }
}
