package defpackage;
public final class kue extends bgf {
    private static final kue zzf;
    private static volatile qof zzg;
    private int zzc;
    private int zzd;
    private int zze;

    static {
        ?? bgfVar = new bgf();
        zzf = bgfVar;
        bgf.g(kue.class, bgfVar);
    }

    @Override
    public final Object d(int i) {
        qof qofVar;
        switch (bve.a[i - 1]) {
            case 1:
                return new bgf();
            case 2:
                return new xff(zzf);
            case 3:
                return new fpf(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                qof qofVar2 = zzg;
                if (qofVar2 == null) {
                    synchronized (kue.class) {
                        qof qofVar3 = zzg;
                        qofVar = qofVar3;
                        if (qofVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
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
