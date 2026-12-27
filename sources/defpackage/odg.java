package defpackage;
public final class odg extends hzg {
    private static final odg zzj;
    private static volatile x7h zzk;
    private int zzc;
    private long zze;
    private ucg zzf;
    private hdg zzh;
    private wcg zzi;
    private String zzd = "";
    private String zzg = "";

    static {
        odg odgVar = new odg();
        zzj = odgVar;
        hzg.g(odg.class, odgVar);
    }

    @Override
    public final Object d(int i) {
        x7h x7hVar;
        switch (heg.a[i - 1]) {
            case 1:
                return new odg();
            case 2:
                return new dzg(zzj);
            case 3:
                return new m8h(zzj, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                x7h x7hVar2 = zzk;
                if (x7hVar2 == null) {
                    synchronized (odg.class) {
                        x7h x7hVar3 = zzk;
                        x7hVar = x7hVar3;
                        if (x7hVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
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
