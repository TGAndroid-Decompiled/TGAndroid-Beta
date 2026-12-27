package defpackage;
public final class ndg extends hzg {
    private static final ndg zzi;
    private static volatile x7h zzj;
    private int zzc;
    private int zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;

    static {
        ?? hzgVar = new hzg();
        zzi = hzgVar;
        hzg.g(ndg.class, hzgVar);
    }

    public static mdg j() {
        return (mdg) ((dzg) zzi.d(5));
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
                return new m8h(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0004\u0005ဂ\u0003", new Object[]{"zzc", "zzd", xeg.g, "zze", "zzf", "zzh", "zzg"});
            case 4:
                return zzi;
            case 5:
                x7h x7hVar2 = zzj;
                if (x7hVar2 == null) {
                    synchronized (ndg.class) {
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

    public final void k(long j) {
        this.zzc |= 2;
        this.zze = j;
    }

    public final void l(long j) {
        this.zzc |= 4;
        this.zzf = j;
    }

    public final void m(long j) {
        this.zzc |= 8;
        this.zzg = j;
    }

    public final void n(long j) {
        this.zzc |= 16;
        this.zzh = j;
    }
}
