package defpackage;
public final class ike extends q6f {
    private static final ike zzl;
    private static volatile gff zzm;
    private int zzc;
    private boolean zze;
    private int zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private boolean zzk;
    private String zzd = "";
    private String zzj = "";

    static {
        ike ikeVar = new ike();
        zzl = ikeVar;
        q6f.g(ike.class, ikeVar);
    }

    @Override
    public final Object d(int i) {
        gff gffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new ike();
            case 2:
                return new m6f(zzl);
            case 3:
                return new vff(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဌ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဈ\u0006\bဇ\u0007", new Object[]{"zzc", "zzd", "zze", "zzf", fme.b, "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzl;
            case 5:
                gff gffVar2 = zzm;
                if (gffVar2 == null) {
                    synchronized (ike.class) {
                        gff gffVar3 = zzm;
                        gffVar = gffVar3;
                        if (gffVar3 == null) {
                            ?? obj = new Object();
                            zzm = obj;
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
