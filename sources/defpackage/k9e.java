package defpackage;
public final class k9e extends bve {
    private static final k9e zzi;
    private static volatile r3f zzj;
    private int zzc;
    private r8e zzd;
    private f9e zze;
    private b9e zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? bveVar = new bve();
        zzi = bveVar;
        bve.g(k9e.class, bveVar);
    }

    public static j9e k() {
        return (j9e) ((xue) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        r3f r3fVar;
        switch (y9e.a[i - 1]) {
            case 1:
                return new bve();
            case 2:
                return new xue(zzi);
            case 3:
                return new g4f(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                r3f r3fVar2 = zzj;
                if (r3fVar2 == null) {
                    synchronized (k9e.class) {
                        r3f r3fVar3 = zzj;
                        r3fVar = r3fVar3;
                        if (r3fVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
                            r3fVar = obj;
                        }
                    }
                    return r3fVar;
                }
                return r3fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                m6d.a();
                break;
        }
        return null;
    }

    public final void j(b9e b9eVar) {
        this.zzf = b9eVar;
        this.zzc |= 4;
    }
}
