package defpackage;
public final class p7h extends ith {
    private static final p7h zzi;
    private static volatile x1i zzj;
    private int zzc;
    private int zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;

    static {
        ?? ithVar = new ith();
        zzi = ithVar;
        ith.g(p7h.class, ithVar);
    }

    public static o7h j() {
        return (o7h) ((eth) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        x1i x1iVar;
        switch (j8h.a[i - 1]) {
            case 1:
                return new ith();
            case 2:
                return new eth(zzi);
            case 3:
                return new n2i(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0004\u0005ဂ\u0003", new Object[]{"zzc", "zzd", z8h.g, "zze", "zzf", "zzh", "zzg"});
            case 4:
                return zzi;
            case 5:
                x1i x1iVar2 = zzj;
                if (x1iVar2 == null) {
                    synchronized (p7h.class) {
                        x1i x1iVar3 = zzj;
                        x1iVar = x1iVar3;
                        if (x1iVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
                            x1iVar = obj;
                        }
                    }
                    return x1iVar;
                }
                return x1iVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                i3g.b();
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
