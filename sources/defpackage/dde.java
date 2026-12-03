package defpackage;
public final class dde extends uye {
    private static final dde zzh;
    private static volatile k7f zzi;
    private int zzc;
    private kce zzd;
    private int zze;
    private uce zzf;
    private jce zzg;

    static {
        ?? uyeVar = new uye();
        zzh = uyeVar;
        uye.g(dde.class, uyeVar);
    }

    @Override
    public final Object d(int i) {
        k7f k7fVar;
        switch (tde.a[i - 1]) {
            case 1:
                return new uye();
            case 2:
                return new qye(zzh);
            case 3:
                return new z7f(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                k7f k7fVar2 = zzi;
                if (k7fVar2 == null) {
                    synchronized (dde.class) {
                        k7f k7fVar3 = zzi;
                        k7fVar = k7fVar3;
                        if (k7fVar3 == null) {
                            ?? obj = new Object();
                            zzi = obj;
                            k7fVar = obj;
                        }
                    }
                    return k7fVar;
                }
                return k7fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                g7d.b();
                break;
        }
        return null;
    }
}
