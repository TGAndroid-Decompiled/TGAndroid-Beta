package defpackage;
public final class ohe extends d3f {
    private static final ohe zzi;
    private static volatile tbf zzj;
    private int zzc;
    private vge zzd;
    private jhe zze;
    private fhe zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? d3fVar = new d3f();
        zzi = d3fVar;
        d3f.g(ohe.class, d3fVar);
    }

    public static nhe k() {
        return (nhe) ((z2f) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        tbf tbfVar;
        switch (cie.a[i - 1]) {
            case 1:
                return new d3f();
            case 2:
                return new z2f(zzi);
            case 3:
                return new icf(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                tbf tbfVar2 = zzj;
                if (tbfVar2 == null) {
                    synchronized (ohe.class) {
                        tbf tbfVar3 = zzj;
                        tbfVar = tbfVar3;
                        if (tbfVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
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

    public final void j(fhe fheVar) {
        this.zzf = fheVar;
        this.zzc |= 4;
    }
}
