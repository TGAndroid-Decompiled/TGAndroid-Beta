package defpackage;
public final class tfe extends j1f {
    private static final tfe zzi;
    private static volatile z9f zzj;
    private int zzc;
    private afe zzd;
    private ofe zze;
    private kfe zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? j1fVar = new j1f();
        zzi = j1fVar;
        j1f.g(tfe.class, j1fVar);
    }

    public static sfe k() {
        return (sfe) ((f1f) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        z9f z9fVar;
        switch (hge.a[i - 1]) {
            case 1:
                return new j1f();
            case 2:
                return new f1f(zzi);
            case 3:
                return new oaf(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                z9f z9fVar2 = zzj;
                if (z9fVar2 == null) {
                    synchronized (tfe.class) {
                        z9f z9fVar3 = zzj;
                        z9fVar = z9fVar3;
                        if (z9fVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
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

    public final void j(kfe kfeVar) {
        this.zzf = kfeVar;
        this.zzc |= 4;
    }
}
