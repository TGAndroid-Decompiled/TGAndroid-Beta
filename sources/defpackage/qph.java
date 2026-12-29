package defpackage;
public final class qph extends a8h {
    private static final qph zzb;

    static {
        ?? a8hVar = new a8h();
        zzb = a8hVar;
        a8h.k(qph.class, a8hVar);
    }

    public static qph n() {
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
                    return new c6h(zzb);
                }
                return new a8h();
            }
            return new qgh(zzb, "\u0004\u0000", null);
        }
        return (byte) 1;
    }
}
