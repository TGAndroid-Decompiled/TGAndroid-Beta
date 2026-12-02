package defpackage;
public final class kce extends vye {
    private static final kce zzg;
    private static volatile l7f zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        kce kceVar = new kce();
        zzg = kceVar;
        vye.g(kce.class, kceVar);
    }

    @Override
    public final Object d(int i) {
        l7f l7fVar;
        switch (ude.a[i - 1]) {
            case 1:
                return new kce();
            case 2:
                return new rye(zzg);
            case 3:
                return new a8f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", kee.h, "zze", kee.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                l7f l7fVar2 = zzh;
                if (l7fVar2 == null) {
                    synchronized (kce.class) {
                        l7f l7fVar3 = zzh;
                        l7fVar = l7fVar3;
                        if (l7fVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            l7fVar = obj;
                        }
                    }
                    return l7fVar;
                }
                return l7fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                h7d.b();
                break;
        }
        return null;
    }
}
