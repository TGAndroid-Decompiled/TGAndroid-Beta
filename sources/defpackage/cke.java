package defpackage;
public final class cke extends p6f {
    private static final cke zzf;
    private static volatile fff zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        cke ckeVar = new cke();
        zzf = ckeVar;
        p6f.g(cke.class, ckeVar);
    }

    public static bke k() {
        return (bke) ((l6f) zzf.d(5));
    }

    @Override
    public final Object d(int i) {
        fff fffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new cke();
            case 2:
                return new l6f(zzf);
            case 3:
                return new uff(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                fff fffVar2 = zzg;
                if (fffVar2 == null) {
                    synchronized (cke.class) {
                        fff fffVar3 = zzg;
                        fffVar = fffVar3;
                        if (fffVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
                            fffVar = obj;
                        }
                    }
                    return fffVar;
                }
                return fffVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                hed.b();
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
