package defpackage;
public final class jbe extends wxe {
    private static final dze zzd = new kfd((byte) 2);
    private static final jbe zze;
    private static volatile l6f zzf;
    private ize zzc = wxe.i();

    static {
        jbe jbeVar = new jbe();
        zze = jbeVar;
        wxe.g(jbe.class, jbeVar);
    }

    @Override
    public final Object d(int i) {
        l6f l6fVar;
        switch (uce.a[i - 1]) {
            case 1:
                return new jbe();
            case 2:
                return new sxe(zze);
            case 3:
                return new a7f(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", kde.h});
            case 4:
                return zze;
            case 5:
                l6f l6fVar2 = zzf;
                if (l6fVar2 == null) {
                    synchronized (jbe.class) {
                        l6f l6fVar3 = zzf;
                        l6fVar = l6fVar3;
                        if (l6fVar3 == null) {
                            ?? obj = new Object();
                            zzf = obj;
                            l6fVar = obj;
                        }
                    }
                    return l6fVar;
                }
                return l6fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                s5d.b();
                break;
        }
        return null;
    }
}
