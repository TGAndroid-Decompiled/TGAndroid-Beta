package defpackage;
public final class afe extends p0f {
    private static final afe zzi;
    private static volatile f9f zzj;
    private int zzc;
    private hee zzd;
    private vee zze;
    private ree zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? p0fVar = new p0f();
        zzi = p0fVar;
        p0f.g(afe.class, p0fVar);
    }

    public static zee k() {
        return (zee) ((l0f) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        f9f f9fVar;
        switch (ofe.a[i - 1]) {
            case 1:
                return new p0f();
            case 2:
                return new l0f(zzi);
            case 3:
                return new u9f(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                f9f f9fVar2 = zzj;
                if (f9fVar2 == null) {
                    synchronized (afe.class) {
                        f9f f9fVar3 = zzj;
                        f9fVar = f9fVar3;
                        if (f9fVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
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

    public final void j(ree reeVar) {
        this.zzf = reeVar;
        this.zzc |= 4;
    }
}
