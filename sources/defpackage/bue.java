package defpackage;
public final class bue extends bgf {
    private static final bue zzj;
    private static volatile qof zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        ?? bgfVar = new bgf();
        zzj = bgfVar;
        bgf.g(bue.class, bgfVar);
    }

    @Override
    public final Object d(int i) {
        qof qofVar;
        switch (bve.a[i - 1]) {
            case 1:
                return new bgf();
            case 2:
                return new xff(zzj);
            case 3:
                return new fpf(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", rve.f, "zze", rve.e, "zzf", rve.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                qof qofVar2 = zzk;
                if (qofVar2 == null) {
                    synchronized (bue.class) {
                        qof qofVar3 = zzk;
                        qofVar = qofVar3;
                        if (qofVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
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
