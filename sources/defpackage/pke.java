package defpackage;
public final class pke extends p6f {
    private static final pke zzj;
    private static volatile fff zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        ?? p6fVar = new p6f();
        zzj = p6fVar;
        p6f.g(pke.class, p6fVar);
    }

    @Override
    public final Object d(int i) {
        fff fffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new p6f();
            case 2:
                return new l6f(zzj);
            case 3:
                return new uff(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", fme.f, "zze", fme.e, "zzf", fme.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                fff fffVar2 = zzk;
                if (fffVar2 == null) {
                    synchronized (pke.class) {
                        fff fffVar3 = zzk;
                        fffVar = fffVar3;
                        if (fffVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
                            fffVar = obj;
                        }
                    }
                    return fffVar;
                }
                return fffVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                hed.b();
                break;
        }
        return null;
    }
}
