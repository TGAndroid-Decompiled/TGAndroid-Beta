package defpackage;
public final class mze extends kde {
    private static final mze zzb;
    private int zzd;
    private iee zze = wle.e;
    private String zzf = "";
    private boolean zzg;

    static {
        mze mzeVar = new mze();
        zzb = mzeVar;
        kde.k(mze.class, mzeVar);
    }

    public static void n(mze mzeVar, boolean z) {
        mzeVar.zzd |= 2;
        mzeVar.zzg = z;
    }

    public static mze o() {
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
                    return new mbe(zzb);
                }
                return new mze();
            }
            return new cme(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", cze.class, "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
