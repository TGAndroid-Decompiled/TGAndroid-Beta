package defpackage;
public final class nze extends lde {
    private static final nze zzb;
    private int zzd;
    private jee zze = xle.e;
    private String zzf = "";
    private boolean zzg;

    static {
        nze nzeVar = new nze();
        zzb = nzeVar;
        lde.k(nze.class, nzeVar);
    }

    public static void n(nze nzeVar, boolean z) {
        nzeVar.zzd |= 2;
        nzeVar.zzg = z;
    }

    public static nze o() {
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
                    return new nbe(zzb);
                }
                return new nze();
            }
            return new dme(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", dze.class, "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
