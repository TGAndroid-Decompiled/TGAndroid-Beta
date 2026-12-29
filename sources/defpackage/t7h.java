package defpackage;
public final class t7h extends ith {
    private static final t7h zzh;
    private static volatile x1i zzi;
    private int zzc;
    private a7h zzd;
    private int zze;
    private k7h zzf;
    private z6h zzg;

    static {
        ?? ithVar = new ith();
        zzh = ithVar;
        ith.g(t7h.class, ithVar);
    }

    @Override
    public final Object d(int i) {
        x1i x1iVar;
        switch (j8h.a[i - 1]) {
            case 1:
                return new ith();
            case 2:
                return new eth(zzh);
            case 3:
                return new n2i(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                x1i x1iVar2 = zzi;
                if (x1iVar2 == null) {
                    synchronized (t7h.class) {
                        x1i x1iVar3 = zzi;
                        x1iVar = x1iVar3;
                        if (x1iVar3 == null) {
                            ?? obj = new Object();
                            zzi = obj;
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
