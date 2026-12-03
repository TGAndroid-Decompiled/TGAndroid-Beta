package defpackage;
public final class vgf extends cqf {
    private static final vgf zzb;
    private int zzd;
    private String zze = "";
    private long zzf;

    static {
        vgf vgfVar = new vgf();
        zzb = vgfVar;
        cqf.e(vgf.class, vgfVar);
    }

    @Override
    public final Object h(int i, cqf cqfVar) {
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
                    return new bqf(zzb);
                }
                return new vgf();
            }
            return new zrf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
