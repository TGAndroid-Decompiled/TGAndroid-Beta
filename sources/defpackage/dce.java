package defpackage;
public final class dce extends xxe {
    private static final dce zzf;
    private static volatile m6f zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        ?? xxeVar = new xxe();
        zzf = xxeVar;
        xxe.g(dce.class, xxeVar);
    }

    @Override
    public final Object d(int i) {
        m6f m6fVar;
        switch (vce.a[i - 1]) {
            case 1:
                return new xxe();
            case 2:
                return new txe(zzf);
            case 3:
                return new b7f(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                m6f m6fVar2 = zzg;
                if (m6fVar2 == null) {
                    synchronized (dce.class) {
                        m6f m6fVar3 = zzg;
                        m6fVar = m6fVar3;
                        if (m6fVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
                            m6fVar = obj;
                        }
                    }
                    return m6fVar;
                }
                return m6fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                u5d.b();
                break;
        }
        return null;
    }
}
