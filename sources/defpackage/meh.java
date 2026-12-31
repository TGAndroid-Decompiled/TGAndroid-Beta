package defpackage;
public final class meh extends w0i {
    private static final e2i zzd = new pqf((byte) 3);
    private static final meh zze;
    private static volatile m9i zzf;
    private j2i zzc = w0i.i();

    static {
        meh mehVar = new meh();
        zze = mehVar;
        w0i.g(meh.class, mehVar);
    }

    @Override
    public final Object d(int i) {
        m9i m9iVar;
        switch (xfh.a[i - 1]) {
            case 1:
                return new meh();
            case 2:
                return new s0i(zze);
            case 3:
                return new bai(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", ngh.h});
            case 4:
                return zze;
            case 5:
                m9i m9iVar2 = zzf;
                if (m9iVar2 == null) {
                    synchronized (meh.class) {
                        m9i m9iVar3 = zzf;
                        m9iVar = m9iVar3;
                        if (m9iVar3 == null) {
                            ?? obj = new Object();
                            zzf = obj;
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
