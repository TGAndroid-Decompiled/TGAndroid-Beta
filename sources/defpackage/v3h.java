package defpackage;
public final class v3h extends oph {
    private static final v3h zzi;
    private static volatile eyh zzj;
    private int zzc;
    private int zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;

    static {
        ?? ophVar = new oph();
        zzi = ophVar;
        oph.g(v3h.class, ophVar);
    }

    public static u3h j() {
        return (u3h) ((kph) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        eyh eyhVar;
        switch (p4h.a[i - 1]) {
            case 1:
                return new oph();
            case 2:
                return new kph(zzi);
            case 3:
                return new tyh(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0004\u0005ဂ\u0003", new Object[]{"zzc", "zzd", f5h.g, "zze", "zzf", "zzh", "zzg"});
            case 4:
                return zzi;
            case 5:
                eyh eyhVar2 = zzj;
                if (eyhVar2 == null) {
                    synchronized (v3h.class) {
                        eyh eyhVar3 = zzj;
                        eyhVar = eyhVar3;
                        if (eyhVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
                            eyhVar = obj;
                        }
                    }
                    return eyhVar;
                }
                return eyhVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                i1g.a();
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
