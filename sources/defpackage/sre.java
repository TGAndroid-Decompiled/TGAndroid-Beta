package defpackage;
public final class sre extends odf {
    private static final sre zzi;
    private static volatile dmf zzj;
    private int zzc;
    private int zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;

    static {
        ?? odfVar = new odf();
        zzi = odfVar;
        odf.g(sre.class, odfVar);
    }

    public static rre j() {
        return (rre) ((kdf) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        dmf dmfVar;
        switch (mse.a[i - 1]) {
            case 1:
                return new odf();
            case 2:
                return new kdf(zzi);
            case 3:
                return new smf(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0004\u0005ဂ\u0003", new Object[]{"zzc", "zzd", cte.g, "zze", "zzf", "zzh", "zzg"});
            case 4:
                return zzi;
            case 5:
                dmf dmfVar2 = zzj;
                if (dmfVar2 == null) {
                    synchronized (sre.class) {
                        dmf dmfVar3 = zzj;
                        dmfVar = dmfVar3;
                        if (dmfVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
                            dmfVar = obj;
                        }
                    }
                    return dmfVar;
                }
                return dmfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                hpd.a();
                break;
        }
        return null;
    }

    public final void k(long j) {
        this.zzc |= 2;
        this.zze = j;
    }

    public final void l(long j) {
        this.zzc |= 4;
        this.zzf = j;
    }

    public final void m(long j) {
        this.zzc |= 8;
        this.zzg = j;
    }

    public final void n(long j) {
        this.zzc |= 16;
        this.zzh = j;
    }
}
