package defpackage;
public final class c3h extends oph {
    private static final c3h zzf;
    private static volatile eyh zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        c3h c3hVar = new c3h();
        zzf = c3hVar;
        oph.g(c3h.class, c3hVar);
    }

    public static b3h k() {
        return (b3h) ((kph) zzf.d(5));
    }

    @Override
    public final Object d(int i) {
        eyh eyhVar;
        switch (p4h.a[i - 1]) {
            case 1:
                return new c3h();
            case 2:
                return new kph(zzf);
            case 3:
                return new tyh(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                eyh eyhVar2 = zzg;
                if (eyhVar2 == null) {
                    synchronized (c3h.class) {
                        eyh eyhVar3 = zzg;
                        eyhVar = eyhVar3;
                        if (eyhVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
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

    public final void j(String str) {
        str.getClass();
        this.zzc |= 1;
        this.zzd = str;
    }

    public final void m(String str) {
        this.zzc |= 2;
        this.zze = str;
    }
}
