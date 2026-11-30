package defpackage;
public final class rbf extends imf {
    private static final rbf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        ?? imfVar = new imf();
        zzb = imfVar;
        imf.e(rbf.class, imfVar);
    }

    public static pbf l() {
        return (pbf) zzb.j();
    }

    public static void m(rbf rbfVar, int i) {
        rbfVar.zzd |= 2;
        rbfVar.zzf = i;
    }

    public static void n(rbf rbfVar, int i) {
        rbfVar.zzd |= 4;
        rbfVar.zzg = i;
    }

    public static void o(rbf rbfVar, int i) {
        rbfVar.zzd |= 8;
        rbfVar.zzh = i;
    }

    public static void p(rbf rbfVar, int i) {
        rbfVar.zzd |= 16;
        rbfVar.zzi = i;
    }

    public static void q(rbf rbfVar, int i) {
        rbfVar.zze = i - 1;
        rbfVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, imf imfVar) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return null;
                        }
                        return zzb;
                    }
                    return new hmf(zzb);
                }
                return new imf();
            }
            return new fof(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", pmf.y, "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
