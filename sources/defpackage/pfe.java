package defpackage;
public final class pfe extends j1f {
    private static final pfe zzf;
    private static volatile z9f zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        ?? j1fVar = new j1f();
        zzf = j1fVar;
        j1f.g(pfe.class, j1fVar);
    }

    @Override
    public final Object d(int i) {
        z9f z9fVar;
        switch (hge.a[i - 1]) {
            case 1:
                return new j1f();
            case 2:
                return new f1f(zzf);
            case 3:
                return new oaf(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                z9f z9fVar2 = zzg;
                if (z9fVar2 == null) {
                    synchronized (pfe.class) {
                        z9f z9fVar3 = zzg;
                        z9fVar = z9fVar3;
                        if (z9fVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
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
