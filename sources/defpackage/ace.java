package defpackage;
public final class ace extends wxe {
    private static final ace zzi;
    private static volatile l6f zzj;
    private int zzc;
    private int zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;

    static {
        ?? wxeVar = new wxe();
        zzi = wxeVar;
        wxe.g(ace.class, wxeVar);
    }

    public static zbe j() {
        return (zbe) ((sxe) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        l6f l6fVar;
        switch (uce.a[i - 1]) {
            case 1:
                return new wxe();
            case 2:
                return new sxe(zzi);
            case 3:
                return new a7f(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0004\u0005ဂ\u0003", new Object[]{"zzc", "zzd", kde.g, "zze", "zzf", "zzh", "zzg"});
            case 4:
                return zzi;
            case 5:
                l6f l6fVar2 = zzj;
                if (l6fVar2 == null) {
                    synchronized (ace.class) {
                        l6f l6fVar3 = zzj;
                        l6fVar = l6fVar3;
                        if (l6fVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
                            l6fVar = obj;
                        }
                    }
                    return l6fVar;
                }
                return l6fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                s5d.b();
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
