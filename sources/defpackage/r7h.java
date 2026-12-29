package defpackage;
public final class r7h extends ith {
    private static final r7h zzf;
    private static volatile x1i zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        ?? ithVar = new ith();
        zzf = ithVar;
        ith.g(r7h.class, ithVar);
    }

    @Override
    public final Object d(int i) {
        x1i x1iVar;
        switch (j8h.a[i - 1]) {
            case 1:
                return new ith();
            case 2:
                return new eth(zzf);
            case 3:
                return new n2i(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                x1i x1iVar2 = zzg;
                if (x1iVar2 == null) {
                    synchronized (r7h.class) {
                        x1i x1iVar3 = zzg;
                        x1iVar = x1iVar3;
                        if (x1iVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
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
