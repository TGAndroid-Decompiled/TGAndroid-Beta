package defpackage;
public final class neh extends w0i {
    private static final neh zzg;
    private static volatile m9i zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        neh nehVar = new neh();
        zzg = nehVar;
        w0i.g(neh.class, nehVar);
    }

    @Override
    public final Object d(int i) {
        m9i m9iVar;
        switch (xfh.a[i - 1]) {
            case 1:
                return new neh();
            case 2:
                return new s0i(zzg);
            case 3:
                return new bai(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", ngh.h, "zze", ngh.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                m9i m9iVar2 = zzh;
                if (m9iVar2 == null) {
                    synchronized (neh.class) {
                        m9i m9iVar3 = zzh;
                        m9iVar = m9iVar3;
                        if (m9iVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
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
