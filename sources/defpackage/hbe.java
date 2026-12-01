package defpackage;
public final class hbe extends txe {
    private static final hbe zzg;
    private static volatile i6f zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        hbe hbeVar = new hbe();
        zzg = hbeVar;
        txe.g(hbe.class, hbeVar);
    }

    @Override
    public final Object d(int i) {
        i6f i6fVar;
        switch (rce.a[i - 1]) {
            case 1:
                return new hbe();
            case 2:
                return new pxe(zzg);
            case 3:
                return new x6f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", hde.h, "zze", hde.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                i6f i6fVar2 = zzh;
                if (i6fVar2 == null) {
                    synchronized (hbe.class) {
                        i6f i6fVar3 = zzh;
                        i6fVar = i6fVar3;
                        if (i6fVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            i6fVar = obj;
                        }
                    }
                    return i6fVar;
                }
                return i6fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                p5d.b();
                break;
        }
        return null;
    }
}
