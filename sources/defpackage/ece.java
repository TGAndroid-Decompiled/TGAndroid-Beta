package defpackage;
public final class ece extends wxe {
    private static final ece zzh;
    private static volatile l6f zzi;
    private int zzc;
    private lbe zzd;
    private int zze;
    private vbe zzf;
    private kbe zzg;

    static {
        ?? wxeVar = new wxe();
        zzh = wxeVar;
        wxe.g(ece.class, wxeVar);
    }

    @Override
    public final Object d(int i) {
        l6f l6fVar;
        switch (uce.a[i - 1]) {
            case 1:
                return new wxe();
            case 2:
                return new sxe(zzh);
            case 3:
                return new a7f(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                l6f l6fVar2 = zzi;
                if (l6fVar2 == null) {
                    synchronized (ece.class) {
                        l6f l6fVar3 = zzi;
                        l6fVar = l6fVar3;
                        if (l6fVar3 == null) {
                            ?? obj = new Object();
                            zzi = obj;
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
}
