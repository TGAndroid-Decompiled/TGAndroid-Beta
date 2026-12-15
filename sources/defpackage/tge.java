package defpackage;
public final class tge extends h3f {
    private static final tge zzf;
    private static volatile xbf zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        tge tgeVar = new tge();
        zzf = tgeVar;
        h3f.g(tge.class, tgeVar);
    }

    public static sge k() {
        return (sge) ((d3f) zzf.d(5));
    }

    @Override
    public final Object d(int i) {
        xbf xbfVar;
        switch (gie.a[i - 1]) {
            case 1:
                return new tge();
            case 2:
                return new d3f(zzf);
            case 3:
                return new mcf(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                xbf xbfVar2 = zzg;
                if (xbfVar2 == null) {
                    synchronized (tge.class) {
                        xbf xbfVar3 = zzg;
                        xbfVar = xbfVar3;
                        if (xbfVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
                            xbfVar = obj;
                        }
                    }
                    return xbfVar;
                }
                return xbfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                bbd.b();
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
