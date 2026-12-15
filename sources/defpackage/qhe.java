package defpackage;
public final class qhe extends f3f {
    private static final qhe zzi;
    private static volatile vbf zzj;
    private int zzc;
    private xge zzd;
    private lhe zze;
    private hhe zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? f3fVar = new f3f();
        zzi = f3fVar;
        f3f.g(qhe.class, f3fVar);
    }

    public static phe k() {
        return (phe) ((b3f) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        vbf vbfVar;
        switch (eie.a[i - 1]) {
            case 1:
                return new f3f();
            case 2:
                return new b3f(zzi);
            case 3:
                return new kcf(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                vbf vbfVar2 = zzj;
                if (vbfVar2 == null) {
                    synchronized (qhe.class) {
                        vbf vbfVar3 = zzj;
                        vbfVar = vbfVar3;
                        if (vbfVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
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

    public final void j(hhe hheVar) {
        this.zzf = hheVar;
        this.zzc |= 4;
    }
}
