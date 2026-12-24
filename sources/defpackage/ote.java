package defpackage;
public final class ote extends bgf {
    private static final ote zzf;
    private static volatile qof zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        ote oteVar = new ote();
        zzf = oteVar;
        bgf.g(ote.class, oteVar);
    }

    public static nte k() {
        return (nte) ((xff) zzf.d(5));
    }

    @Override
    public final Object d(int i) {
        qof qofVar;
        switch (bve.a[i - 1]) {
            case 1:
                return new ote();
            case 2:
                return new xff(zzf);
            case 3:
                return new fpf(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                qof qofVar2 = zzg;
                if (qofVar2 == null) {
                    synchronized (ote.class) {
                        qof qofVar3 = zzg;
                        qofVar = qofVar3;
                        if (qofVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
                            qofVar = obj;
                        }
                    }
                    return qofVar;
                }
                return qofVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                uod.b();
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
