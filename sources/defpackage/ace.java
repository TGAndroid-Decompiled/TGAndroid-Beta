package defpackage;
public final class ace extends txe {
    private static final ace zzf;
    private static volatile i6f zzg;
    private int zzc;
    private int zzd;
    private int zze;

    static {
        ?? txeVar = new txe();
        zzf = txeVar;
        txe.g(ace.class, txeVar);
    }

    @Override
    public final Object d(int i) {
        i6f i6fVar;
        switch (rce.a[i - 1]) {
            case 1:
                return new txe();
            case 2:
                return new pxe(zzf);
            case 3:
                return new x6f(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                i6f i6fVar2 = zzg;
                if (i6fVar2 == null) {
                    synchronized (ace.class) {
                        i6f i6fVar3 = zzg;
                        i6fVar = i6fVar3;
                        if (i6fVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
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
