package defpackage;
public final class hdg extends hzg {
    private static final hdg zzj;
    private static volatile x7h zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        ?? hzgVar = new hzg();
        zzj = hzgVar;
        hzg.g(hdg.class, hzgVar);
    }

    @Override
    public final Object d(int i) {
        x7h x7hVar;
        switch (heg.a[i - 1]) {
            case 1:
                return new hzg();
            case 2:
                return new dzg(zzj);
            case 3:
                return new m8h(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", xeg.f, "zze", xeg.e, "zzf", xeg.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                x7h x7hVar2 = zzk;
                if (x7hVar2 == null) {
                    synchronized (hdg.class) {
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
