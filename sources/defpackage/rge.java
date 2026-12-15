package defpackage;
public final class rge extends f3f {
    private static final rge zzf;
    private static volatile vbf zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        rge rgeVar = new rge();
        zzf = rgeVar;
        f3f.g(rge.class, rgeVar);
    }

    public static qge k() {
        return (qge) ((b3f) zzf.d(5));
    }

    @Override
    public final Object d(int i) {
        vbf vbfVar;
        switch (eie.a[i - 1]) {
            case 1:
                return new rge();
            case 2:
                return new b3f(zzf);
            case 3:
                return new kcf(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                vbf vbfVar2 = zzg;
                if (vbfVar2 == null) {
                    synchronized (rge.class) {
                        vbf vbfVar3 = zzg;
                        vbfVar = vbfVar3;
                        if (vbfVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
                            vbfVar = obj;
                        }
                    }
                    return vbfVar;
                }
                return vbfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                zad.b();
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
