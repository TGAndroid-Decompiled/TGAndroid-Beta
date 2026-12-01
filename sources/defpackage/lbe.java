package defpackage;
public final class lbe extends wxe {
    private static final lbe zzd;
    private static volatile l6f zze;
    private tze zzc = c7f.d;

    static {
        lbe lbeVar = new lbe();
        zzd = lbeVar;
        wxe.g(lbe.class, lbeVar);
    }

    @Override
    public final Object d(int i) {
        l6f l6fVar;
        switch (uce.a[i - 1]) {
            case 1:
                return new lbe();
            case 2:
                return new sxe(zzd);
            case 3:
                return new a7f(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", dce.class});
            case 4:
                return zzd;
            case 5:
                l6f l6fVar2 = zze;
                if (l6fVar2 == null) {
                    synchronized (lbe.class) {
                        l6f l6fVar3 = zze;
                        l6fVar = l6fVar3;
                        if (l6fVar3 == null) {
                            ?? obj = new Object();
                            zze = obj;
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
