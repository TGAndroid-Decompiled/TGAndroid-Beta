package defpackage;
public final class kte extends ice {
    private static final kte zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        kte kteVar = new kte();
        zzb = kteVar;
        ice.k(kte.class, kteVar);
    }

    public static void n(kte kteVar, String str) {
        kteVar.zzd |= 8;
        kteVar.zzh = str;
    }

    public static void o(kte kteVar, String str) {
        str.getClass();
        kteVar.zzd |= 2;
        kteVar.zzf = str;
    }

    public static void p(kte kteVar, int i) {
        kteVar.zzd |= 16;
        kteVar.zzi = i;
    }

    public static void q(kte kteVar, int i) {
        kteVar.zzg = ksb.e(i);
        kteVar.zzd |= 4;
    }

    public static void r(kte kteVar, int i) {
        kteVar.zzd |= 1;
        kteVar.zze = i;
    }

    public static rse s() {
        return (rse) zzb.f();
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
                return new kte();
            }
            return new ale(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", d1e.d, "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
