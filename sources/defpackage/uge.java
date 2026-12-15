package defpackage;
public final class uge extends f3f {
    private static final uge zzg;
    private static volatile vbf zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        uge ugeVar = new uge();
        zzg = ugeVar;
        f3f.g(uge.class, ugeVar);
    }

    @Override
    public final Object d(int i) {
        vbf vbfVar;
        switch (eie.a[i - 1]) {
            case 1:
                return new uge();
            case 2:
                return new b3f(zzg);
            case 3:
                return new kcf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", uie.h, "zze", uie.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                vbf vbfVar2 = zzh;
                if (vbfVar2 == null) {
                    synchronized (uge.class) {
                        vbf vbfVar3 = zzh;
                        vbfVar = vbfVar3;
                        if (vbfVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            vbfVar = obj;
                        }
                    }
                    return vbfVar;
                }
                return vbfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                zad.b();
                break;
        }
        return null;
    }
}
