package defpackage;
public final class cke extends q6f {
    private static final cke zzf;
    private static volatile gff zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        cke ckeVar = new cke();
        zzf = ckeVar;
        q6f.g(cke.class, ckeVar);
    }

    public static bke k() {
        return (bke) ((m6f) zzf.d(5));
    }

    @Override
    public final Object d(int i) {
        gff gffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new cke();
            case 2:
                return new m6f(zzf);
            case 3:
                return new vff(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                gff gffVar2 = zzg;
                if (gffVar2 == null) {
                    synchronized (cke.class) {
                        gff gffVar3 = zzg;
                        gffVar = gffVar3;
                        if (gffVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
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

    public final void j(String str) {
        str.getClass();
        this.zzc |= 1;
        this.zzd = str;
    }

    public final void m(String str) {
        this.zzc |= 2;
        this.zze = str;
    }
}
