package defpackage;
public final class aph extends a8h {
    private static final aph zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        aph aphVar = new aph();
        zzb = aphVar;
        a8h.k(aph.class, aphVar);
    }

    public static void n(aph aphVar, String str) {
        aphVar.zzd |= 8;
        aphVar.zzh = str;
    }

    public static void o(aph aphVar, String str) {
        str.getClass();
        aphVar.zzd |= 2;
        aphVar.zzf = str;
    }

    public static void p(aph aphVar, int i) {
        aphVar.zzd |= 16;
        aphVar.zzi = i;
    }

    public static void q(aph aphVar, int i) {
        aphVar.zzg = zkg.c(i);
        aphVar.zzd |= 4;
    }

    public static void r(aph aphVar, int i) {
        aphVar.zzd |= 1;
        aphVar.zze = i;
    }

    public static hoh s() {
        return (hoh) zzb.f();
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
                    return new c6h(zzb);
                }
                return new aph();
            }
            return new qgh(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", wwg.d, "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
