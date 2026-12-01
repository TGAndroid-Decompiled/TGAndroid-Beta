package defpackage;
public final class gce extends wxe {
    private static final gce zzi;
    private static volatile l6f zzj;
    private int zzc;
    private nbe zzd;
    private bce zze;
    private xbe zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? wxeVar = new wxe();
        zzi = wxeVar;
        wxe.g(gce.class, wxeVar);
    }

    public static fce k() {
        return (fce) ((sxe) zzi.d(5));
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
                return new a7f(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                l6f l6fVar2 = zzj;
                if (l6fVar2 == null) {
                    synchronized (gce.class) {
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

    public final void j(xbe xbeVar) {
        this.zzf = xbeVar;
        this.zzc |= 4;
    }
}
