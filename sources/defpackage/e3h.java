package defpackage;
public final class e3h extends oph {
    private static final wqh zzd = new pef((byte) 3);
    private static final e3h zze;
    private static volatile eyh zzf;
    private brh zzc = oph.i();

    static {
        e3h e3hVar = new e3h();
        zze = e3hVar;
        oph.g(e3h.class, e3hVar);
    }

    @Override
    public final Object d(int i) {
        eyh eyhVar;
        switch (p4h.a[i - 1]) {
            case 1:
                return new e3h();
            case 2:
                return new kph(zze);
            case 3:
                return new tyh(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", f5h.h});
            case 4:
                return zze;
            case 5:
                eyh eyhVar2 = zzf;
                if (eyhVar2 == null) {
                    synchronized (e3h.class) {
                        eyh eyhVar3 = zzf;
                        eyhVar = eyhVar3;
                        if (eyhVar3 == null) {
                            ?? obj = new Object();
                            zzf = obj;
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
