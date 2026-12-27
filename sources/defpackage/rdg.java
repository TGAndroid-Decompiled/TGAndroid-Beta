package defpackage;
public final class rdg extends hzg {
    private static final rdg zzh;
    private static volatile x7h zzi;
    private int zzc;
    private ycg zzd;
    private int zze;
    private idg zzf;
    private xcg zzg;

    static {
        ?? hzgVar = new hzg();
        zzh = hzgVar;
        hzg.g(rdg.class, hzgVar);
    }

    @Override
    public final Object d(int i) {
        x7h x7hVar;
        switch (heg.a[i - 1]) {
            case 1:
                return new hzg();
            case 2:
                return new dzg(zzh);
            case 3:
                return new m8h(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                x7h x7hVar2 = zzi;
                if (x7hVar2 == null) {
                    synchronized (rdg.class) {
                        x7h x7hVar3 = zzi;
                        x7hVar = x7hVar3;
                        if (x7hVar3 == null) {
                            ?? obj = new Object();
                            zzi = obj;
                            x7hVar = obj;
                        }
                    }
                    return x7hVar;
                }
                return x7hVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                yaf.a();
                break;
        }
        return null;
    }
}
