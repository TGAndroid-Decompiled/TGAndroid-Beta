package defpackage;
public final class d9e extends nve {
    private static final d9e zzd;
    private static volatile d4f zze;
    private kxe zzc = u4f.d;

    static {
        d9e d9eVar = new d9e();
        zzd = d9eVar;
        nve.g(d9e.class, d9eVar);
    }

    @Override
    public final Object d(int i) {
        d4f d4fVar;
        switch (mae.a[i - 1]) {
            case 1:
                return new d9e();
            case 2:
                return new jve(zzd);
            case 3:
                return new s4f(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", v9e.class});
            case 4:
                return zzd;
            case 5:
                d4f d4fVar2 = zze;
                if (d4fVar2 == null) {
                    synchronized (d9e.class) {
                        d4f d4fVar3 = zze;
                        d4fVar = d4fVar3;
                        if (d4fVar3 == null) {
                            ?? obj = new Object();
                            zze = obj;
                            d4fVar = obj;
                        }
                    }
                    return d4fVar;
                }
                return d4fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                w3d.b();
                break;
        }
        return null;
    }
}
