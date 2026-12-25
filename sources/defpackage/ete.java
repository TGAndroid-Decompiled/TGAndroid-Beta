package defpackage;
public final class ete extends sef {
    private static final ete zzi;
    private static volatile hnf zzj;
    private int zzc;
    private lse zzd;
    private zse zze;
    private vse zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? sefVar = new sef();
        zzi = sefVar;
        sef.g(ete.class, sefVar);
    }

    public static dte k() {
        return (dte) ((oef) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        hnf hnfVar;
        switch (ste.a[i - 1]) {
            case 1:
                return new sef();
            case 2:
                return new oef(zzi);
            case 3:
                return new wnf(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                hnf hnfVar2 = zzj;
                if (hnfVar2 == null) {
                    synchronized (ete.class) {
                        hnf hnfVar3 = zzj;
                        hnfVar = hnfVar3;
                        if (hnfVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
                            hnfVar = obj;
                        }
                    }
                    return hnfVar;
                }
                return hnfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                pod.b();
                break;
        }
        return null;
    }

    public final void j(vse vseVar) {
        this.zzf = vseVar;
        this.zzc |= 4;
    }
}
