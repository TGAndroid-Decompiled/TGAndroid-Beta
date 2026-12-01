package defpackage;
public final class hbe extends wxe {
    private static final hbe zzf;
    private static volatile l6f zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        hbe hbeVar = new hbe();
        zzf = hbeVar;
        wxe.g(hbe.class, hbeVar);
    }

    public static gbe k() {
        return (gbe) ((sxe) zzf.d(5));
    }

    @Override
    public final Object d(int i) {
        l6f l6fVar;
        switch (uce.a[i - 1]) {
            case 1:
                return new hbe();
            case 2:
                return new sxe(zzf);
            case 3:
                return new a7f(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                l6f l6fVar2 = zzg;
                if (l6fVar2 == null) {
                    synchronized (hbe.class) {
                        l6f l6fVar3 = zzg;
                        l6fVar = l6fVar3;
                        if (l6fVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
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
