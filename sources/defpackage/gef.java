package defpackage;
public final class gef extends dse {
    private static final gef zzb;
    private int zzd;
    private bte zze = p0f.e;
    private String zzf = "";
    private boolean zzg;

    static {
        gef gefVar = new gef();
        zzb = gefVar;
        dse.k(gef.class, gefVar);
    }

    public static void n(gef gefVar, boolean z) {
        gefVar.zzd |= 2;
        gefVar.zzg = z;
    }

    public static gef o() {
        return zzb;
    }

    @Override
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            return zzb;
                        }
                        throw null;
                    }
                    return new fqe(zzb);
                }
                return new gef();
            }
            return new v0f(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", wdf.class, "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
