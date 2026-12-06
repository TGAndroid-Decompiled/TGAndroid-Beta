package defpackage;
public final class vee extends p0f {
    private static final vee zzj;
    private static volatile f9f zzk;
    private int zzc;
    private long zze;
    private bee zzf;
    private oee zzh;
    private dee zzi;
    private String zzd = "";
    private String zzg = "";

    static {
        vee veeVar = new vee();
        zzj = veeVar;
        p0f.g(vee.class, veeVar);
    }

    @Override
    public final Object d(int i) {
        f9f f9fVar;
        switch (ofe.a[i - 1]) {
            case 1:
                return new vee();
            case 2:
                return new l0f(zzj);
            case 3:
                return new u9f(zzj, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                f9f f9fVar2 = zzk;
                if (f9fVar2 == null) {
                    synchronized (vee.class) {
                        f9f f9fVar3 = zzk;
                        f9fVar = f9fVar3;
                        if (f9fVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
                            f9fVar = obj;
                        }
                    }
                    return f9fVar;
                }
                return f9fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                i8d.b();
                break;
        }
        return null;
    }
}
