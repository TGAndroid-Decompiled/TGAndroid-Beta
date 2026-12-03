package defpackage;
public final class fde extends uye {
    private static final fde zzi;
    private static volatile k7f zzj;
    private int zzc;
    private mce zzd;
    private ade zze;
    private wce zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? uyeVar = new uye();
        zzi = uyeVar;
        uye.g(fde.class, uyeVar);
    }

    public static ede k() {
        return (ede) ((qye) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        k7f k7fVar;
        switch (tde.a[i - 1]) {
            case 1:
                return new uye();
            case 2:
                return new qye(zzi);
            case 3:
                return new z7f(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                k7f k7fVar2 = zzj;
                if (k7fVar2 == null) {
                    synchronized (fde.class) {
                        k7f k7fVar3 = zzj;
                        k7fVar = k7fVar3;
                        if (k7fVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
                            k7fVar = obj;
                        }
                    }
                    return k7fVar;
                }
                return k7fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                h7d.b();
                break;
        }
        return null;
    }

    public final void j(wce wceVar) {
        this.zzf = wceVar;
        this.zzc |= 4;
    }
}
