package defpackage;
public final class pvg extends ydg {
    private static final pvg zzb;

    static {
        ?? ydgVar = new ydg();
        zzb = ydgVar;
        ydg.k(pvg.class, ydgVar);
    }

    public static pvg n() {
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
                    return new acg(zzb);
                }
                return new ydg();
            }
            return new pmg(zzb, "\u0004\u0000", null);
        }
        return (byte) 1;
    }
}
