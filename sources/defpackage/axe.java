package defpackage;
public final class axe extends yfe {
    private static final axe zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        axe axeVar = new axe();
        zzb = axeVar;
        yfe.k(axe.class, axeVar);
    }

    public static void n(axe axeVar, String str) {
        axeVar.zzd |= 8;
        axeVar.zzh = str;
    }

    public static void o(axe axeVar, String str) {
        str.getClass();
        axeVar.zzd |= 2;
        axeVar.zzf = str;
    }

    public static void p(axe axeVar, int i) {
        axeVar.zzd |= 16;
        axeVar.zzi = i;
    }

    public static void q(axe axeVar, int i) {
        axeVar.zzg = kwb.e(i);
        axeVar.zzd |= 4;
    }

    public static void r(axe axeVar, int i) {
        axeVar.zzd |= 1;
        axeVar.zze = i;
    }

    public static hwe s() {
        return (hwe) zzb.f();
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
                    return new aee(zzb);
                }
                return new axe();
            }
            return new qoe(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", u4e.d, "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
