package defpackage;
public final class fge extends t2f {
    private static final fge zzf;
    private static volatile jbf zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        fge fgeVar = new fge();
        zzf = fgeVar;
        t2f.g(fge.class, fgeVar);
    }

    public static ege k() {
        return (ege) ((p2f) zzf.d(5));
    }

    @Override
    public final Object d(int i) {
        jbf jbfVar;
        switch (she.a[i - 1]) {
            case 1:
                return new fge();
            case 2:
                return new p2f(zzf);
            case 3:
                return new ybf(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                jbf jbfVar2 = zzg;
                if (jbfVar2 == null) {
                    synchronized (fge.class) {
                        jbf jbfVar3 = zzg;
                        jbfVar = jbfVar3;
                        if (jbfVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
                            jbfVar = obj;
                        }
                    }
                    return jbfVar;
                }
                return jbfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                oad.b();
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
