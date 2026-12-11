package defpackage;
public final class qee extends a1f {
    private static final qee zzg;
    private static volatile q9f zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        qee qeeVar = new qee();
        zzg = qeeVar;
        a1f.g(qee.class, qeeVar);
    }

    @Override
    public final Object d(int i) {
        q9f q9fVar;
        switch (age.a[i - 1]) {
            case 1:
                return new qee();
            case 2:
                return new w0f(zzg);
            case 3:
                return new faf(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", qge.h, "zze", qge.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                q9f q9fVar2 = zzh;
                if (q9fVar2 == null) {
                    synchronized (qee.class) {
                        q9f q9fVar3 = zzh;
                        q9fVar = q9fVar3;
                        if (q9fVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            q9fVar = obj;
                        }
                    }
                    return q9fVar;
                }
                return q9fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                t8d.b();
                break;
        }
        return null;
    }
}
