package defpackage;
public final class hue extends bgf {
    private static final hue zzi;
    private static volatile qof zzj;
    private int zzc;
    private int zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;

    static {
        ?? bgfVar = new bgf();
        zzi = bgfVar;
        bgf.g(hue.class, bgfVar);
    }

    public static gue j() {
        return (gue) ((xff) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        qof qofVar;
        switch (bve.a[i - 1]) {
            case 1:
                return new bgf();
            case 2:
                return new xff(zzi);
            case 3:
                return new fpf(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0004\u0005ဂ\u0003", new Object[]{"zzc", "zzd", rve.g, "zze", "zzf", "zzh", "zzg"});
            case 4:
                return zzi;
            case 5:
                qof qofVar2 = zzj;
                if (qofVar2 == null) {
                    synchronized (hue.class) {
                        qof qofVar3 = zzj;
                        qofVar = qofVar3;
                        if (qofVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
                            qofVar = obj;
                        }
                    }
                    return qofVar;
                }
                return qofVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                uod.b();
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
