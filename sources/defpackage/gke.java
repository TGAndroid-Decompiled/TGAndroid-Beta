package defpackage;
public final class gke extends p6f {
    private static final gke zzd;
    private static volatile fff zze;
    private m8f zzc = wff.d;

    static {
        gke gkeVar = new gke();
        zzd = gkeVar;
        p6f.g(gke.class, gkeVar);
    }

    @Override
    public final Object d(int i) {
        fff fffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new gke();
            case 2:
                return new l6f(zzd);
            case 3:
                return new uff(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", yke.class});
            case 4:
                return zzd;
            case 5:
                fff fffVar2 = zze;
                if (fffVar2 == null) {
                    synchronized (gke.class) {
                        fff fffVar3 = zze;
                        fffVar = fffVar3;
                        if (fffVar3 == null) {
                            ?? obj = new Object();
                            zze = obj;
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
