package defpackage;
public final class ice extends uye {
    private static final b0f zzd = new jgd((byte) 2);
    private static final ice zze;
    private static volatile k7f zzf;
    private g0f zzc = uye.i();

    static {
        ice iceVar = new ice();
        zze = iceVar;
        uye.g(ice.class, iceVar);
    }

    @Override
    public final Object d(int i) {
        k7f k7fVar;
        switch (tde.a[i - 1]) {
            case 1:
                return new ice();
            case 2:
                return new qye(zze);
            case 3:
                return new z7f(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", jee.h});
            case 4:
                return zze;
            case 5:
                k7f k7fVar2 = zzf;
                if (k7fVar2 == null) {
                    synchronized (ice.class) {
                        k7f k7fVar3 = zzf;
                        k7fVar = k7fVar3;
                        if (k7fVar3 == null) {
                            ?? obj = new Object();
                            zzf = obj;
                            k7fVar = obj;
                        }
                    }
                    return k7fVar;
                }
                return k7fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                g7d.b();
                break;
        }
        return null;
    }
}
