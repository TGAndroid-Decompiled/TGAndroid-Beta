package defpackage;
public final class b4h extends oph {
    private static final b4h zzi;
    private static volatile eyh zzj;
    private int zzc;
    private i3h zzd;
    private w3h zze;
    private s3h zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? ophVar = new oph();
        zzi = ophVar;
        oph.g(b4h.class, ophVar);
    }

    public static a4h k() {
        return (a4h) ((kph) zzi.d(5));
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
                return new tyh(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                eyh eyhVar2 = zzj;
                if (eyhVar2 == null) {
                    synchronized (b4h.class) {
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

    public final void j(s3h s3hVar) {
        this.zzf = s3hVar;
        this.zzc |= 4;
    }
}
