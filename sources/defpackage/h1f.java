package defpackage;
public final class h1f extends ffe {
    private static final h1f zzb;
    private int zzd;
    private dge zze = rne.e;
    private String zzf = "";
    private boolean zzg;

    static {
        h1f h1fVar = new h1f();
        zzb = h1fVar;
        ffe.k(h1f.class, h1fVar);
    }

    public static void n(h1f h1fVar, boolean z) {
        h1fVar.zzd |= 2;
        h1fVar.zzg = z;
    }

    public static h1f o() {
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
                    return new hde(zzb);
                }
                return new h1f();
            }
            return new xne(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", x0f.class, "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
