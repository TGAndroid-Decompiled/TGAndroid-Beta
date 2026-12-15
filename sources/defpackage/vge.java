package defpackage;
public final class vge extends h3f {
    private static final o4f zzd = new wkd((byte) 2);
    private static final vge zze;
    private static volatile xbf zzf;
    private t4f zzc = h3f.i();

    static {
        vge vgeVar = new vge();
        zze = vgeVar;
        h3f.g(vge.class, vgeVar);
    }

    @Override
    public final Object d(int i) {
        xbf xbfVar;
        switch (gie.a[i - 1]) {
            case 1:
                return new vge();
            case 2:
                return new d3f(zze);
            case 3:
                return new mcf(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", wie.h});
            case 4:
                return zze;
            case 5:
                xbf xbfVar2 = zzf;
                if (xbfVar2 == null) {
                    synchronized (vge.class) {
                        xbf xbfVar3 = zzf;
                        xbfVar = xbfVar3;
                        if (xbfVar3 == null) {
                            ?? obj = new Object();
                            zzf = obj;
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
