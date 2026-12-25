package defpackage;
public final class fse extends sef {
    private static final fse zzf;
    private static volatile hnf zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        fse fseVar = new fse();
        zzf = fseVar;
        sef.g(fse.class, fseVar);
    }

    public static ese k() {
        return (ese) ((oef) zzf.d(5));
    }

    @Override
    public final Object d(int i) {
        hnf hnfVar;
        switch (ste.a[i - 1]) {
            case 1:
                return new fse();
            case 2:
                return new oef(zzf);
            case 3:
                return new wnf(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                hnf hnfVar2 = zzg;
                if (hnfVar2 == null) {
                    synchronized (fse.class) {
                        hnf hnfVar3 = zzg;
                        hnfVar = hnfVar3;
                        if (hnfVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
                            hnfVar = obj;
                        }
                    }
                    return hnfVar;
                }
                return hnfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                pod.b();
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
