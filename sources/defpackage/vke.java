package defpackage;
public final class vke extends q6f {
    private static final vke zzi;
    private static volatile gff zzj;
    private int zzc;
    private int zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;

    static {
        ?? q6fVar = new q6f();
        zzi = q6fVar;
        q6f.g(vke.class, q6fVar);
    }

    public static uke j() {
        return (uke) ((m6f) zzi.d(5));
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
                return new vff(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0004\u0005ဂ\u0003", new Object[]{"zzc", "zzd", fme.g, "zze", "zzf", "zzh", "zzg"});
            case 4:
                return zzi;
            case 5:
                gff gffVar2 = zzj;
                if (gffVar2 == null) {
                    synchronized (vke.class) {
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
