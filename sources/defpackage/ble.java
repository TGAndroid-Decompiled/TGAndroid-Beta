package defpackage;
public final class ble extends q6f {
    private static final ble zzi;
    private static volatile gff zzj;
    private int zzc;
    private ike zzd;
    private wke zze;
    private ske zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? q6fVar = new q6f();
        zzi = q6fVar;
        q6f.g(ble.class, q6fVar);
    }

    public static ale k() {
        return (ale) ((m6f) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        gff gffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new q6f();
            case 2:
                return new m6f(zzi);
            case 3:
                return new vff(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                gff gffVar2 = zzj;
                if (gffVar2 == null) {
                    synchronized (ble.class) {
                        gff gffVar3 = zzj;
                        gffVar = gffVar3;
                        if (gffVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
                            gffVar = obj;
                        }
                    }
                    return gffVar;
                }
                return gffVar2;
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
