package defpackage;
public final class ble extends p6f {
    private static final ble zzi;
    private static volatile fff zzj;
    private int zzc;
    private ike zzd;
    private wke zze;
    private ske zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? p6fVar = new p6f();
        zzi = p6fVar;
        p6f.g(ble.class, p6fVar);
    }

    public static ale k() {
        return (ale) ((l6f) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        fff fffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new p6f();
            case 2:
                return new l6f(zzi);
            case 3:
                return new uff(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                fff fffVar2 = zzj;
                if (fffVar2 == null) {
                    synchronized (ble.class) {
                        fff fffVar3 = zzj;
                        fffVar = fffVar3;
                        if (fffVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
                            fffVar = obj;
                        }
                    }
                    return fffVar;
                }
                return fffVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                hed.b();
                break;
        }
        return null;
    }

    public final void j(ske skeVar) {
        this.zzf = skeVar;
        this.zzc |= 4;
    }
}
