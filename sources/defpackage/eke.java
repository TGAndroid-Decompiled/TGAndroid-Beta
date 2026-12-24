package defpackage;
public final class eke extends q6f {
    private static final x7f zzd = new eod((byte) 2);
    private static final eke zze;
    private static volatile gff zzf;
    private c8f zzc = q6f.i();

    static {
        eke ekeVar = new eke();
        zze = ekeVar;
        q6f.g(eke.class, ekeVar);
    }

    @Override
    public final Object d(int i) {
        gff gffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new eke();
            case 2:
                return new m6f(zze);
            case 3:
                return new vff(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", fme.h});
            case 4:
                return zze;
            case 5:
                gff gffVar2 = zzf;
                if (gffVar2 == null) {
                    synchronized (eke.class) {
                        gff gffVar3 = zzf;
                        gffVar = gffVar3;
                        if (gffVar3 == null) {
                            ?? obj = new Object();
                            zzf = obj;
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
