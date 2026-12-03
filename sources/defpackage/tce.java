package defpackage;
public final class tce extends uye {
    private static final tce zzj;
    private static volatile k7f zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        ?? uyeVar = new uye();
        zzj = uyeVar;
        uye.g(tce.class, uyeVar);
    }

    @Override
    public final Object d(int i) {
        k7f k7fVar;
        switch (tde.a[i - 1]) {
            case 1:
                return new uye();
            case 2:
                return new qye(zzj);
            case 3:
                return new z7f(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", jee.f, "zze", jee.e, "zzf", jee.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                k7f k7fVar2 = zzk;
                if (k7fVar2 == null) {
                    synchronized (tce.class) {
                        k7f k7fVar3 = zzk;
                        k7fVar = k7fVar3;
                        if (k7fVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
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
                h7d.b();
                break;
        }
        return null;
    }
}
