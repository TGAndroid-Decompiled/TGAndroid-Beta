package defpackage;
public final class lye extends ice {
    private static final lye zzb;
    private int zzd;
    private gde zze = uke.e;
    private String zzf = "";
    private boolean zzg;

    static {
        lye lyeVar = new lye();
        zzb = lyeVar;
        ice.k(lye.class, lyeVar);
    }

    public static void n(lye lyeVar, boolean z) {
        lyeVar.zzd |= 2;
        lyeVar.zzg = z;
    }

    public static lye o() {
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
                    return new kae(zzb);
                }
                return new lye();
            }
            return new ale(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", bye.class, "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
