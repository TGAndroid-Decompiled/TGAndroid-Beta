package defpackage;
public final class o0g extends h7g {
    private static final o0g zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private byte zzh = 2;

    static {
        o0g o0gVar = new o0g();
        zzb = o0gVar;
        h7g.e(o0g.class, o0gVar);
    }

    @Override
    public final Object h(int i, h7g h7gVar) {
        int i2 = i - 1;
        if (i2 != 0) {
            byte b = 1;
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            if (h7gVar == null) {
                                b = 0;
                            }
                            this.zzh = b;
                            return null;
                        }
                        return zzb;
                    }
                    return new g7g(zzb);
                }
                return new o0g();
            }
            return new e9g(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ᴌ\u0000\u0002င\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", sye.r, "zzf", "zzg", bs5.y});
        }
        return Byte.valueOf(this.zzh);
    }
}
