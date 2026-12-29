package defpackage;
public final class q7h extends ith {
    private static final q7h zzj;
    private static volatile x1i zzk;
    private int zzc;
    private long zze;
    private w6h zzf;
    private j7h zzh;
    private y6h zzi;
    private String zzd = "";
    private String zzg = "";

    static {
        q7h q7hVar = new q7h();
        zzj = q7hVar;
        ith.g(q7h.class, q7hVar);
    }

    @Override
    public final Object d(int i) {
        x1i x1iVar;
        switch (j8h.a[i - 1]) {
            case 1:
                return new q7h();
            case 2:
                return new eth(zzj);
            case 3:
                return new n2i(zzj, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                x1i x1iVar2 = zzk;
                if (x1iVar2 == null) {
                    synchronized (q7h.class) {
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
