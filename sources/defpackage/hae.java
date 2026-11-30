package defpackage;
public final class hae extends uwe {
    private static final bye zzd = new hed((byte) 2);
    private static final hae zze;
    private static volatile j5f zzf;
    private gye zzc = uwe.i();

    static {
        hae haeVar = new hae();
        zze = haeVar;
        uwe.g(hae.class, haeVar);
    }

    @Override
    public final Object d(int i) {
        j5f j5fVar;
        switch (sbe.a[i - 1]) {
            case 1:
                return new hae();
            case 2:
                return new qwe(zze);
            case 3:
                return new y5f(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", ice.h});
            case 4:
                return zze;
            case 5:
                j5f j5fVar2 = zzf;
                if (j5fVar2 == null) {
                    synchronized (hae.class) {
                        j5f j5fVar3 = zzf;
                        j5fVar = j5fVar3;
                        if (j5fVar3 == null) {
                            ?? obj = new Object();
                            zzf = obj;
                            j5fVar = obj;
                        }
                    }
                    return j5fVar;
                }
                return j5fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                p4d.b();
                break;
        }
        return null;
    }
}
