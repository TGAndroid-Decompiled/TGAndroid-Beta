package defpackage;
public final class o0h extends ydg {
    private static final o0h zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private fxg zzg;
    private rxg zzh;

    static {
        o0h o0hVar = new o0h();
        zzb = o0hVar;
        ydg.k(o0h.class, o0hVar);
    }

    public static void n(o0h o0hVar, zsg zsgVar) {
        o0hVar.zzf = zsgVar;
        o0hVar.zze = 2;
    }

    public static void o(o0h o0hVar, ztg ztgVar) {
        o0hVar.zzf = ztgVar;
        o0hVar.zze = 3;
    }

    public static void p(o0h o0hVar, pvg pvgVar) {
        pvgVar.getClass();
        o0hVar.zzf = pvgVar;
        o0hVar.zze = 7;
    }

    public static void q(o0h o0hVar, fxg fxgVar) {
        fxgVar.getClass();
        o0hVar.zzg = fxgVar;
        o0hVar.zzd |= 1;
    }

    public static void r(o0h o0hVar, t1h t1hVar) {
        o0hVar.zzf = t1hVar;
        o0hVar.zze = 8;
    }

    public static void s(o0h o0hVar, i2h i2hVar) {
        o0hVar.zzf = i2hVar;
        o0hVar.zze = 4;
    }

    public static f0h t() {
        return (f0h) zzb.f();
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
                    return new acg(zzb);
                }
                return new o0h();
            }
            return new pmg(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", zsg.class, ztg.class, i2h.class, pwg.class, "zzh", pvg.class, t1h.class});
        }
        return (byte) 1;
    }
}
