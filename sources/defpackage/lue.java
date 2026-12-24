package defpackage;
public final class lue extends bgf {
    private static final lue zzh;
    private static volatile qof zzi;
    private int zzc;
    private ste zzd;
    private int zze;
    private cue zzf;
    private rte zzg;

    static {
        ?? bgfVar = new bgf();
        zzh = bgfVar;
        bgf.g(lue.class, bgfVar);
    }

    @Override
    public final Object d(int i) {
        qof qofVar;
        switch (bve.a[i - 1]) {
            case 1:
                return new bgf();
            case 2:
                return new xff(zzh);
            case 3:
                return new fpf(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                qof qofVar2 = zzi;
                if (qofVar2 == null) {
                    synchronized (lue.class) {
                        qof qofVar3 = zzi;
                        qofVar = qofVar3;
                        if (qofVar3 == null) {
                            ?? obj = new Object();
                            zzi = obj;
                            qofVar = obj;
                        }
                    }
                    return qofVar;
                }
                return qofVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                uod.b();
                break;
        }
        return null;
    }
}
