package defpackage;
public final class fke extends q6f {
    private static final fke zzg;
    private static volatile gff zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        fke fkeVar = new fke();
        zzg = fkeVar;
        q6f.g(fke.class, fkeVar);
    }

    @Override
    public final Object d(int i) {
        gff gffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new fke();
            case 2:
                return new m6f(zzg);
            case 3:
                return new vff(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", fme.h, "zze", fme.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                gff gffVar2 = zzh;
                if (gffVar2 == null) {
                    synchronized (fke.class) {
                        gff gffVar3 = zzh;
                        gffVar = gffVar3;
                        if (gffVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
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
