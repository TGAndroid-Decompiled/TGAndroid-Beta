package defpackage;
public final class dce extends txe {
    private static final dce zzi;
    private static volatile i6f zzj;
    private int zzc;
    private kbe zzd;
    private ybe zze;
    private ube zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? txeVar = new txe();
        zzi = txeVar;
        txe.g(dce.class, txeVar);
    }

    public static cce k() {
        return (cce) ((pxe) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        i6f i6fVar;
        switch (rce.a[i - 1]) {
            case 1:
                return new txe();
            case 2:
                return new pxe(zzi);
            case 3:
                return new x6f(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                i6f i6fVar2 = zzj;
                if (i6fVar2 == null) {
                    synchronized (dce.class) {
                        i6f i6fVar3 = zzj;
                        i6fVar = i6fVar3;
                        if (i6fVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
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

    public final void j(ube ubeVar) {
        this.zzf = ubeVar;
        this.zzc |= 4;
    }
}
