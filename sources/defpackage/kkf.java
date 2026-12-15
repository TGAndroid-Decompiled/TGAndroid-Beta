package defpackage;
public final class kkf extends luf {
    private static final kkf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        ?? lufVar = new luf();
        zzb = lufVar;
        luf.e(kkf.class, lufVar);
    }

    public static ikf l() {
        return (ikf) zzb.j();
    }

    public static void m(kkf kkfVar, int i) {
        kkfVar.zzd |= 2;
        kkfVar.zzf = i;
    }

    public static void n(kkf kkfVar, int i) {
        kkfVar.zze = i - 1;
        kkfVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, luf lufVar) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return null;
                        }
                        return zzb;
                    }
                    return new kuf(zzb);
                }
                return new luf();
            }
            return new iwf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", elf.y, "zzf"});
        }
        return (byte) 1;
    }
}
