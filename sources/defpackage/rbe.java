package defpackage;
public final class rbe extends txe {
    private static final rbe zzj;
    private static volatile i6f zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        ?? txeVar = new txe();
        zzj = txeVar;
        txe.g(rbe.class, txeVar);
    }

    @Override
    public final Object d(int i) {
        i6f i6fVar;
        switch (rce.a[i - 1]) {
            case 1:
                return new txe();
            case 2:
                return new pxe(zzj);
            case 3:
                return new x6f(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", hde.f, "zze", hde.e, "zzf", hde.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                i6f i6fVar2 = zzk;
                if (i6fVar2 == null) {
                    synchronized (rbe.class) {
                        i6f i6fVar3 = zzk;
                        i6fVar = i6fVar3;
                        if (i6fVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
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
