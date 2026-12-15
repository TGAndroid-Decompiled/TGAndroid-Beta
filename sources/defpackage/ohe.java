package defpackage;
public final class ohe extends h3f {
    private static final ohe zzf;
    private static volatile xbf zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        ?? h3fVar = new h3f();
        zzf = h3fVar;
        h3f.g(ohe.class, h3fVar);
    }

    @Override
    public final Object d(int i) {
        xbf xbfVar;
        switch (gie.a[i - 1]) {
            case 1:
                return new h3f();
            case 2:
                return new d3f(zzf);
            case 3:
                return new mcf(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                xbf xbfVar2 = zzg;
                if (xbfVar2 == null) {
                    synchronized (ohe.class) {
                        xbf xbfVar3 = zzg;
                        xbfVar = xbfVar3;
                        if (xbfVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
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
}
