package defpackage;
public final class ucg extends hzg {
    private static final ucg zzf;
    private static volatile x7h zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        ucg ucgVar = new ucg();
        zzf = ucgVar;
        hzg.g(ucg.class, ucgVar);
    }

    public static tcg k() {
        return (tcg) ((dzg) zzf.d(5));
    }

    @Override
    public final Object d(int i) {
        x7h x7hVar;
        switch (heg.a[i - 1]) {
            case 1:
                return new ucg();
            case 2:
                return new dzg(zzf);
            case 3:
                return new m8h(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                x7h x7hVar2 = zzg;
                if (x7hVar2 == null) {
                    synchronized (ucg.class) {
                        x7h x7hVar3 = zzg;
                        x7hVar = x7hVar3;
                        if (x7hVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
                            x7hVar = obj;
                        }
                    }
                    return x7hVar;
                }
                return x7hVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                yaf.a();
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
