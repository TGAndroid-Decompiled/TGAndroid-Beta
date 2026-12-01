package defpackage;
public final class kbe extends wxe {
    private static final kbe zzg;
    private static volatile l6f zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        kbe kbeVar = new kbe();
        zzg = kbeVar;
        wxe.g(kbe.class, kbeVar);
    }

    @Override
    public final Object d(int i) {
        l6f l6fVar;
        switch (uce.a[i - 1]) {
            case 1:
                return new kbe();
            case 2:
                return new sxe(zzg);
            case 3:
                return new a7f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", kde.h, "zze", kde.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                l6f l6fVar2 = zzh;
                if (l6fVar2 == null) {
                    synchronized (kbe.class) {
                        l6f l6fVar3 = zzh;
                        l6fVar = l6fVar3;
                        if (l6fVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            l6fVar = obj;
                        }
                    }
                    return l6fVar;
                }
                return l6fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                s5d.b();
                break;
        }
        return null;
    }
}
