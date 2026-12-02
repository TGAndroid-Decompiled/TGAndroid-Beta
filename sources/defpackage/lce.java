package defpackage;
public final class lce extends vye {
    private static final lce zzd;
    private static volatile l7f zze;
    private s0f zzc = c8f.d;

    static {
        lce lceVar = new lce();
        zzd = lceVar;
        vye.g(lce.class, lceVar);
    }

    @Override
    public final Object d(int i) {
        l7f l7fVar;
        switch (ude.a[i - 1]) {
            case 1:
                return new lce();
            case 2:
                return new rye(zzd);
            case 3:
                return new a8f(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", dde.class});
            case 4:
                return zzd;
            case 5:
                l7f l7fVar2 = zze;
                if (l7fVar2 == null) {
                    synchronized (lce.class) {
                        l7f l7fVar3 = zze;
                        l7fVar = l7fVar3;
                        if (l7fVar3 == null) {
                            ?? obj = new Object();
                            zze = obj;
                            l7fVar = obj;
                        }
                    }
                    return l7fVar;
                }
                return l7fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                h7d.b();
                break;
        }
        return null;
    }
}
