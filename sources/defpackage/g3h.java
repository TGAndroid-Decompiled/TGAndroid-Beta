package defpackage;
public final class g3h extends oph {
    private static final g3h zzd;
    private static volatile eyh zze;
    private mrh zzc = wyh.d;

    static {
        g3h g3hVar = new g3h();
        zzd = g3hVar;
        oph.g(g3h.class, g3hVar);
    }

    @Override
    public final Object d(int i) {
        eyh eyhVar;
        switch (p4h.a[i - 1]) {
            case 1:
                return new g3h();
            case 2:
                return new kph(zzd);
            case 3:
                return new tyh(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", y3h.class});
            case 4:
                return zzd;
            case 5:
                eyh eyhVar2 = zze;
                if (eyhVar2 == null) {
                    synchronized (g3h.class) {
                        eyh eyhVar3 = zze;
                        eyhVar = eyhVar3;
                        if (eyhVar3 == null) {
                            ?? obj = new Object();
                            zze = obj;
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
