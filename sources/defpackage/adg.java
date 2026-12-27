package defpackage;
public final class adg extends hzg {
    private static final adg zzl;
    private static volatile x7h zzm;
    private int zzc;
    private boolean zze;
    private int zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private boolean zzk;
    private String zzd = "";
    private String zzj = "";

    static {
        adg adgVar = new adg();
        zzl = adgVar;
        hzg.g(adg.class, adgVar);
    }

    @Override
    public final Object d(int i) {
        x7h x7hVar;
        switch (heg.a[i - 1]) {
            case 1:
                return new adg();
            case 2:
                return new dzg(zzl);
            case 3:
                return new m8h(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဌ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဈ\u0006\bဇ\u0007", new Object[]{"zzc", "zzd", "zze", "zzf", xeg.b, "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzl;
            case 5:
                x7h x7hVar2 = zzm;
                if (x7hVar2 == null) {
                    synchronized (adg.class) {
                        x7h x7hVar3 = zzm;
                        x7hVar = x7hVar3;
                        if (x7hVar3 == null) {
                            ?? obj = new Object();
                            zzm = obj;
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
