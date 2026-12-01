package defpackage;
public final class gbe extends txe {
    private static final aze zzd = new hfd((byte) 2);
    private static final gbe zze;
    private static volatile i6f zzf;
    private fze zzc = txe.i();

    static {
        gbe gbeVar = new gbe();
        zze = gbeVar;
        txe.g(gbe.class, gbeVar);
    }

    @Override
    public final Object d(int i) {
        i6f i6fVar;
        switch (rce.a[i - 1]) {
            case 1:
                return new gbe();
            case 2:
                return new pxe(zze);
            case 3:
                return new x6f(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", hde.h});
            case 4:
                return zze;
            case 5:
                i6f i6fVar2 = zzf;
                if (i6fVar2 == null) {
                    synchronized (gbe.class) {
                        i6f i6fVar3 = zzf;
                        i6fVar = i6fVar3;
                        if (i6fVar3 == null) {
                            ?? obj = new Object();
                            zzf = obj;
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
