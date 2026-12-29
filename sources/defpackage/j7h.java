package defpackage;
public final class j7h extends ith {
    private static final j7h zzj;
    private static volatile x1i zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        ?? ithVar = new ith();
        zzj = ithVar;
        ith.g(j7h.class, ithVar);
    }

    @Override
    public final Object d(int i) {
        x1i x1iVar;
        switch (j8h.a[i - 1]) {
            case 1:
                return new ith();
            case 2:
                return new eth(zzj);
            case 3:
                return new n2i(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", z8h.f, "zze", z8h.e, "zzf", z8h.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                x1i x1iVar2 = zzk;
                if (x1iVar2 == null) {
                    synchronized (j7h.class) {
                        x1i x1iVar3 = zzk;
                        x1iVar = x1iVar3;
                        if (x1iVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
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
