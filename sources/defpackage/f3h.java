package defpackage;
public final class f3h extends oph {
    private static final f3h zzg;
    private static volatile eyh zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        f3h f3hVar = new f3h();
        zzg = f3hVar;
        oph.g(f3h.class, f3hVar);
    }

    @Override
    public final Object d(int i) {
        eyh eyhVar;
        switch (p4h.a[i - 1]) {
            case 1:
                return new f3h();
            case 2:
                return new kph(zzg);
            case 3:
                return new tyh(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", f5h.h, "zze", f5h.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                eyh eyhVar2 = zzh;
                if (eyhVar2 == null) {
                    synchronized (f3h.class) {
                        eyh eyhVar3 = zzh;
                        eyhVar = eyhVar3;
                        if (eyhVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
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
