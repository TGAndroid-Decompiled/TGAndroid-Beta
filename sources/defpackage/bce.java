package defpackage;
public final class bce extends wxe {
    private static final bce zzj;
    private static volatile l6f zzk;
    private int zzc;
    private long zze;
    private hbe zzf;
    private ube zzh;
    private jbe zzi;
    private String zzd = "";
    private String zzg = "";

    static {
        bce bceVar = new bce();
        zzj = bceVar;
        wxe.g(bce.class, bceVar);
    }

    @Override
    public final Object d(int i) {
        l6f l6fVar;
        switch (uce.a[i - 1]) {
            case 1:
                return new bce();
            case 2:
                return new sxe(zzj);
            case 3:
                return new a7f(zzj, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                l6f l6fVar2 = zzk;
                if (l6fVar2 == null) {
                    synchronized (bce.class) {
                        l6f l6fVar3 = zzk;
                        l6fVar = l6fVar3;
                        if (l6fVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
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
