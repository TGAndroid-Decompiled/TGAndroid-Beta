package defpackage;
public final class pge extends d3f {
    private static final pge zzf;
    private static volatile tbf zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        pge pgeVar = new pge();
        zzf = pgeVar;
        d3f.g(pge.class, pgeVar);
    }

    public static oge k() {
        return (oge) ((z2f) zzf.d(5));
    }

    @Override
    public final Object d(int i) {
        tbf tbfVar;
        switch (cie.a[i - 1]) {
            case 1:
                return new pge();
            case 2:
                return new z2f(zzf);
            case 3:
                return new icf(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                tbf tbfVar2 = zzg;
                if (tbfVar2 == null) {
                    synchronized (pge.class) {
                        tbf tbfVar3 = zzg;
                        tbfVar = tbfVar3;
                        if (tbfVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
                            tbfVar = obj;
                        }
                    }
                    return tbfVar;
                }
                return tbfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                xad.b();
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
