package defpackage;
public final class bce extends txe {
    private static final bce zzh;
    private static volatile i6f zzi;
    private int zzc;
    private ibe zzd;
    private int zze;
    private sbe zzf;
    private hbe zzg;

    static {
        ?? txeVar = new txe();
        zzh = txeVar;
        txe.g(bce.class, txeVar);
    }

    @Override
    public final Object d(int i) {
        i6f i6fVar;
        switch (rce.a[i - 1]) {
            case 1:
                return new txe();
            case 2:
                return new pxe(zzh);
            case 3:
                return new x6f(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                i6f i6fVar2 = zzi;
                if (i6fVar2 == null) {
                    synchronized (bce.class) {
                        i6f i6fVar3 = zzi;
                        i6fVar = i6fVar3;
                        if (i6fVar3 == null) {
                            ?? obj = new Object();
                            zzi = obj;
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
