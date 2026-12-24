package defpackage;
public final class eke extends p6f {
    private static final w7f zzd = new eod((byte) 2);
    private static final eke zze;
    private static volatile fff zzf;
    private b8f zzc = p6f.i();

    static {
        eke ekeVar = new eke();
        zze = ekeVar;
        p6f.g(eke.class, ekeVar);
    }

    @Override
    public final Object d(int i) {
        fff fffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new eke();
            case 2:
                return new l6f(zze);
            case 3:
                return new uff(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", fme.h});
            case 4:
                return zze;
            case 5:
                fff fffVar2 = zzf;
                if (fffVar2 == null) {
                    synchronized (eke.class) {
                        fff fffVar3 = zzf;
                        fffVar = fffVar3;
                        if (fffVar3 == null) {
                            ?? obj = new Object();
                            zzf = obj;
                            fffVar = obj;
                        }
                    }
                    return fffVar;
                }
                return fffVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                hed.b();
                break;
        }
        return null;
    }
}
