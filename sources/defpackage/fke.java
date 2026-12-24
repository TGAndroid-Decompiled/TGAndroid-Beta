package defpackage;
public final class fke extends p6f {
    private static final fke zzg;
    private static volatile fff zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        fke fkeVar = new fke();
        zzg = fkeVar;
        p6f.g(fke.class, fkeVar);
    }

    @Override
    public final Object d(int i) {
        fff fffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new fke();
            case 2:
                return new l6f(zzg);
            case 3:
                return new uff(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", fme.h, "zze", fme.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                fff fffVar2 = zzh;
                if (fffVar2 == null) {
                    synchronized (fke.class) {
                        fff fffVar3 = zzh;
                        fffVar = fffVar3;
                        if (fffVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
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
