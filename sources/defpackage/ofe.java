package defpackage;
public final class ofe extends j1f {
    private static final ofe zzj;
    private static volatile z9f zzk;
    private int zzc;
    private long zze;
    private uee zzf;
    private hfe zzh;
    private wee zzi;
    private String zzd = "";
    private String zzg = "";

    static {
        ofe ofeVar = new ofe();
        zzj = ofeVar;
        j1f.g(ofe.class, ofeVar);
    }

    @Override
    public final Object d(int i) {
        z9f z9fVar;
        switch (hge.a[i - 1]) {
            case 1:
                return new ofe();
            case 2:
                return new f1f(zzj);
            case 3:
                return new oaf(zzj, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                z9f z9fVar2 = zzk;
                if (z9fVar2 == null) {
                    synchronized (ofe.class) {
                        z9f z9fVar3 = zzk;
                        z9fVar = z9fVar3;
                        if (z9fVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
                            z9fVar = obj;
                        }
                    }
                    return z9fVar;
                }
                return z9fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                c9d.b();
                break;
        }
        return null;
    }
}
