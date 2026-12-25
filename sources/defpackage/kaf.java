package defpackage;
public final class kaf extends jte {
    private static final kaf zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        kaf kafVar = new kaf();
        zzb = kafVar;
        jte.k(kaf.class, kafVar);
    }

    public static void n(kaf kafVar, String str) {
        kafVar.zzd |= 8;
        kafVar.zzh = str;
    }

    public static void o(kaf kafVar, String str) {
        str.getClass();
        kafVar.zzd |= 2;
        kafVar.zzf = str;
    }

    public static void p(kaf kafVar, int i) {
        kafVar.zzd |= 16;
        kafVar.zzi = i;
    }

    public static void q(kaf kafVar, int i) {
        kafVar.zzg = u9e.c(i);
        kafVar.zzd |= 4;
    }

    public static void r(kaf kafVar, int i) {
        kafVar.zzd |= 1;
        kafVar.zze = i;
    }

    public static r9f s() {
        return (r9f) zzb.f();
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
                    return new lre(zzb);
                }
                return new kaf();
            }
            return new a2f(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", fie.d, "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
