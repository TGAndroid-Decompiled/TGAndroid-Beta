package defpackage;
public final class p3h extends oph {
    private static final p3h zzj;
    private static volatile eyh zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        ?? ophVar = new oph();
        zzj = ophVar;
        oph.g(p3h.class, ophVar);
    }

    @Override
    public final Object d(int i) {
        eyh eyhVar;
        switch (p4h.a[i - 1]) {
            case 1:
                return new oph();
            case 2:
                return new kph(zzj);
            case 3:
                return new tyh(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", f5h.f, "zze", f5h.e, "zzf", f5h.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                eyh eyhVar2 = zzk;
                if (eyhVar2 == null) {
                    synchronized (p3h.class) {
                        eyh eyhVar3 = zzk;
                        eyhVar = eyhVar3;
                        if (eyhVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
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
}
