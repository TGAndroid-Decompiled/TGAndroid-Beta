package defpackage;
public final class lhe extends f3f {
    private static final lhe zzj;
    private static volatile vbf zzk;
    private int zzc;
    private long zze;
    private rge zzf;
    private ehe zzh;
    private tge zzi;
    private String zzd = "";
    private String zzg = "";

    static {
        lhe lheVar = new lhe();
        zzj = lheVar;
        f3f.g(lhe.class, lheVar);
    }

    @Override
    public final Object d(int i) {
        vbf vbfVar;
        switch (eie.a[i - 1]) {
            case 1:
                return new lhe();
            case 2:
                return new b3f(zzj);
            case 3:
                return new kcf(zzj, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                vbf vbfVar2 = zzk;
                if (vbfVar2 == null) {
                    synchronized (lhe.class) {
                        vbf vbfVar3 = zzk;
                        vbfVar = vbfVar3;
                        if (vbfVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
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
