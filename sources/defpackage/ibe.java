package defpackage;
public final class ibe extends txe {
    private static final ibe zzd;
    private static volatile i6f zze;
    private qze zzc = z6f.d;

    static {
        ibe ibeVar = new ibe();
        zzd = ibeVar;
        txe.g(ibe.class, ibeVar);
    }

    @Override
    public final Object d(int i) {
        i6f i6fVar;
        switch (rce.a[i - 1]) {
            case 1:
                return new ibe();
            case 2:
                return new pxe(zzd);
            case 3:
                return new x6f(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", ace.class});
            case 4:
                return zzd;
            case 5:
                i6f i6fVar2 = zze;
                if (i6fVar2 == null) {
                    synchronized (ibe.class) {
                        i6f i6fVar3 = zze;
                        i6fVar = i6fVar3;
                        if (i6fVar3 == null) {
                            ?? obj = new Object();
                            zze = obj;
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
