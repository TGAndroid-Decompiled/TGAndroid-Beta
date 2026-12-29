package defpackage;
public final class a7h extends ith {
    private static final a7h zzd;
    private static volatile x1i zze;
    private fvh zzc = p2i.d;

    static {
        a7h a7hVar = new a7h();
        zzd = a7hVar;
        ith.g(a7h.class, a7hVar);
    }

    @Override
    public final Object d(int i) {
        x1i x1iVar;
        switch (j8h.a[i - 1]) {
            case 1:
                return new a7h();
            case 2:
                return new eth(zzd);
            case 3:
                return new n2i(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", s7h.class});
            case 4:
                return zzd;
            case 5:
                x1i x1iVar2 = zze;
                if (x1iVar2 == null) {
                    synchronized (a7h.class) {
                        x1i x1iVar3 = zze;
                        x1iVar = x1iVar3;
                        if (x1iVar3 == null) {
                            ?? obj = new Object();
                            zze = obj;
                            x1iVar = obj;
                        }
                    }
                    return x1iVar;
                }
                return x1iVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                i3g.b();
                break;
        }
        return null;
    }
}
