package defpackage;
public final class she extends h3f {
    private static final she zzi;
    private static volatile xbf zzj;
    private int zzc;
    private zge zzd;
    private nhe zze;
    private jhe zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? h3fVar = new h3f();
        zzi = h3fVar;
        h3f.g(she.class, h3fVar);
    }

    public static rhe k() {
        return (rhe) ((d3f) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        xbf xbfVar;
        switch (gie.a[i - 1]) {
            case 1:
                return new h3f();
            case 2:
                return new d3f(zzi);
            case 3:
                return new mcf(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                xbf xbfVar2 = zzj;
                if (xbfVar2 == null) {
                    synchronized (she.class) {
                        xbf xbfVar3 = zzj;
                        xbfVar = xbfVar3;
                        if (xbfVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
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

    public final void j(jhe jheVar) {
        this.zzf = jheVar;
        this.zzc |= 4;
    }
}
