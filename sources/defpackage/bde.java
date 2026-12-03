package defpackage;
public final class bde extends uye {
    private static final bde zzf;
    private static volatile k7f zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        ?? uyeVar = new uye();
        zzf = uyeVar;
        uye.g(bde.class, uyeVar);
    }

    @Override
    public final Object d(int i) {
        k7f k7fVar;
        switch (tde.a[i - 1]) {
            case 1:
                return new uye();
            case 2:
                return new qye(zzf);
            case 3:
                return new z7f(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                k7f k7fVar2 = zzg;
                if (k7fVar2 == null) {
                    synchronized (bde.class) {
                        k7f k7fVar3 = zzg;
                        k7fVar = k7fVar3;
                        if (k7fVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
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
