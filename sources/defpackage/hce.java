package defpackage;
public final class hce extends xxe {
    private static final hce zzi;
    private static volatile m6f zzj;
    private int zzc;
    private obe zzd;
    private cce zze;
    private ybe zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? xxeVar = new xxe();
        zzi = xxeVar;
        xxe.g(hce.class, xxeVar);
    }

    public static gce k() {
        return (gce) ((txe) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        m6f m6fVar;
        switch (vce.a[i - 1]) {
            case 1:
                return new xxe();
            case 2:
                return new txe(zzi);
            case 3:
                return new b7f(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                m6f m6fVar2 = zzj;
                if (m6fVar2 == null) {
                    synchronized (hce.class) {
                        m6f m6fVar3 = zzj;
                        m6fVar = m6fVar3;
                        if (m6fVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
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

    public final void j(ybe ybeVar) {
        this.zzf = ybeVar;
        this.zzc |= 4;
    }
}
