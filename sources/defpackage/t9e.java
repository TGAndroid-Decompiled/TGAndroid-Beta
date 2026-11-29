package defpackage;
public final class t9e extends nve {
    private static final t9e zzj;
    private static volatile d4f zzk;
    private int zzc;
    private long zze;
    private z8e zzf;
    private m9e zzh;
    private b9e zzi;
    private String zzd = "";
    private String zzg = "";

    static {
        t9e t9eVar = new t9e();
        zzj = t9eVar;
        nve.g(t9e.class, t9eVar);
    }

    @Override
    public final Object d(int i) {
        d4f d4fVar;
        switch (mae.a[i - 1]) {
            case 1:
                return new t9e();
            case 2:
                return new jve(zzj);
            case 3:
                return new s4f(zzj, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                d4f d4fVar2 = zzk;
                if (d4fVar2 == null) {
                    synchronized (t9e.class) {
                        d4f d4fVar3 = zzk;
                        d4fVar = d4fVar3;
                        if (d4fVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
                            d4fVar = obj;
                        }
                    }
                    return d4fVar;
                }
                return d4fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                w3d.b();
                break;
        }
        return null;
    }
}
