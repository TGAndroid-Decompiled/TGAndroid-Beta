package defpackage;
public final class pke extends q6f {
    private static final pke zzj;
    private static volatile gff zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        ?? q6fVar = new q6f();
        zzj = q6fVar;
        q6f.g(pke.class, q6fVar);
    }

    @Override
    public final Object d(int i) {
        gff gffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new q6f();
            case 2:
                return new m6f(zzj);
            case 3:
                return new vff(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", fme.f, "zze", fme.e, "zzf", fme.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                gff gffVar2 = zzk;
                if (gffVar2 == null) {
                    synchronized (pke.class) {
                        gff gffVar3 = zzk;
                        gffVar = gffVar3;
                        if (gffVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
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
}
