package defpackage;
public final class kbe extends txe {
    private static final kbe zzl;
    private static volatile i6f zzm;
    private int zzc;
    private boolean zze;
    private int zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private boolean zzk;
    private String zzd = "";
    private String zzj = "";

    static {
        kbe kbeVar = new kbe();
        zzl = kbeVar;
        txe.g(kbe.class, kbeVar);
    }

    @Override
    public final Object d(int i) {
        i6f i6fVar;
        switch (rce.a[i - 1]) {
            case 1:
                return new kbe();
            case 2:
                return new pxe(zzl);
            case 3:
                return new x6f(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဌ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဈ\u0006\bဇ\u0007", new Object[]{"zzc", "zzd", "zze", "zzf", hde.b, "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzl;
            case 5:
                i6f i6fVar2 = zzm;
                if (i6fVar2 == null) {
                    synchronized (kbe.class) {
                        i6f i6fVar3 = zzm;
                        i6fVar = i6fVar3;
                        if (i6fVar3 == null) {
                            ?? obj = new Object();
                            zzm = obj;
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
