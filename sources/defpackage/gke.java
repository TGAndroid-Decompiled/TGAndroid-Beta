package defpackage;
public final class gke extends q6f {
    private static final gke zzd;
    private static volatile gff zze;
    private n8f zzc = xff.d;

    static {
        gke gkeVar = new gke();
        zzd = gkeVar;
        q6f.g(gke.class, gkeVar);
    }

    @Override
    public final Object d(int i) {
        gff gffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new gke();
            case 2:
                return new m6f(zzd);
            case 3:
                return new vff(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", yke.class});
            case 4:
                return zzd;
            case 5:
                gff gffVar2 = zze;
                if (gffVar2 == null) {
                    synchronized (gke.class) {
                        gff gffVar3 = zze;
                        gffVar = gffVar3;
                        if (gffVar3 == null) {
                            ?? obj = new Object();
                            zze = obj;
                            gffVar = obj;
                        }
                    }
                    return gffVar;
                }
                return gffVar2;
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
