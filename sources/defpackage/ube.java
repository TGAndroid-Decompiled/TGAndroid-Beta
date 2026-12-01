package defpackage;
public final class ube extends wxe {
    private static final ube zzj;
    private static volatile l6f zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        ?? wxeVar = new wxe();
        zzj = wxeVar;
        wxe.g(ube.class, wxeVar);
    }

    @Override
    public final Object d(int i) {
        l6f l6fVar;
        switch (uce.a[i - 1]) {
            case 1:
                return new wxe();
            case 2:
                return new sxe(zzj);
            case 3:
                return new a7f(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", kde.f, "zze", kde.e, "zzf", kde.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                l6f l6fVar2 = zzk;
                if (l6fVar2 == null) {
                    synchronized (ube.class) {
                        l6f l6fVar3 = zzk;
                        l6fVar = l6fVar3;
                        if (l6fVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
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
