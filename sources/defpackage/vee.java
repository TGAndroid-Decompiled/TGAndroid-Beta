package defpackage;
public final class vee extends l0f {
    private static final vee zzi;
    private static volatile a9f zzj;
    private int zzc;
    private cee zzd;
    private qee zze;
    private mee zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? l0fVar = new l0f();
        zzi = l0fVar;
        l0f.g(vee.class, l0fVar);
    }

    public static uee k() {
        return (uee) ((h0f) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        a9f a9fVar;
        switch (jfe.a[i - 1]) {
            case 1:
                return new l0f();
            case 2:
                return new h0f(zzi);
            case 3:
                return new p9f(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                a9f a9fVar2 = zzj;
                if (a9fVar2 == null) {
                    synchronized (vee.class) {
                        a9f a9fVar3 = zzj;
                        a9fVar = a9fVar3;
                        if (a9fVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
                            a9fVar = obj;
                        }
                    }
                    return a9fVar;
                }
                return a9fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                b8d.b();
                break;
        }
        return null;
    }

    public final void j(mee meeVar) {
        this.zzf = meeVar;
        this.zzc |= 4;
    }
}
