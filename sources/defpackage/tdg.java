package defpackage;
public final class tdg extends hzg {
    private static final tdg zzi;
    private static volatile x7h zzj;
    private int zzc;
    private adg zzd;
    private odg zze;
    private kdg zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? hzgVar = new hzg();
        zzi = hzgVar;
        hzg.g(tdg.class, hzgVar);
    }

    public static sdg k() {
        return (sdg) ((dzg) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        x7h x7hVar;
        switch (heg.a[i - 1]) {
            case 1:
                return new hzg();
            case 2:
                return new dzg(zzi);
            case 3:
                return new m8h(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                x7h x7hVar2 = zzj;
                if (x7hVar2 == null) {
                    synchronized (tdg.class) {
                        x7h x7hVar3 = zzj;
                        x7hVar = x7hVar3;
                        if (x7hVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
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

    public final void j(kdg kdgVar) {
        this.zzf = kdgVar;
        this.zzc |= 4;
    }
}
