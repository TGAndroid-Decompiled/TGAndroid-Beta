package defpackage;
public final class oeh extends w0i {
    private static final oeh zzd;
    private static volatile m9i zze;
    private u2i zzc = dai.d;

    static {
        oeh oehVar = new oeh();
        zzd = oehVar;
        w0i.g(oeh.class, oehVar);
    }

    @Override
    public final Object d(int i) {
        m9i m9iVar;
        switch (xfh.a[i - 1]) {
            case 1:
                return new oeh();
            case 2:
                return new s0i(zzd);
            case 3:
                return new bai(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", gfh.class});
            case 4:
                return zzd;
            case 5:
                m9i m9iVar2 = zze;
                if (m9iVar2 == null) {
                    synchronized (oeh.class) {
                        m9i m9iVar3 = zze;
                        m9iVar = m9iVar3;
                        if (m9iVar3 == null) {
                            ?? obj = new Object();
                            zze = obj;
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
