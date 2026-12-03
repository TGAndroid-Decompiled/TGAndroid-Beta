package defpackage;
public final class mue extends kde {
    private static final mue zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        mue mueVar = new mue();
        zzb = mueVar;
        kde.k(mue.class, mueVar);
    }

    public static void n(mue mueVar, String str) {
        mueVar.zzd |= 8;
        mueVar.zzh = str;
    }

    public static void o(mue mueVar, String str) {
        str.getClass();
        mueVar.zzd |= 2;
        mueVar.zzf = str;
    }

    public static void p(mue mueVar, int i) {
        mueVar.zzd |= 16;
        mueVar.zzi = i;
    }

    public static void q(mue mueVar, int i) {
        mueVar.zzg = zzb.e(i);
        mueVar.zzd |= 4;
    }

    public static void r(mue mueVar, int i) {
        mueVar.zzd |= 1;
        mueVar.zze = i;
    }

    public static tte s() {
        return (tte) zzb.f();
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
                return new mue();
            }
            return new cme(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", g2e.d, "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
