package defpackage;
public final class pye extends mce {
    private static final pye zzb;
    private int zzd;
    private kde zze = yke.e;
    private String zzf = "";
    private boolean zzg;

    static {
        pye pyeVar = new pye();
        zzb = pyeVar;
        mce.k(pye.class, pyeVar);
    }

    public static void n(pye pyeVar, boolean z) {
        pyeVar.zzd |= 2;
        pyeVar.zzg = z;
    }

    public static pye o() {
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
                    return new oae(zzb);
                }
                return new pye();
            }
            return new ele(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", fye.class, "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
