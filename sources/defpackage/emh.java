package defpackage;
public final class emh extends oqh {
    private static final emh zzb;
    private int zzd;
    private String zze = "";

    static {
        emh emhVar = new emh();
        zzb = emhVar;
        oqh.e(emh.class, emhVar);
    }

    @Override
    public final Object h(int i, oqh oqhVar) {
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
                    return new nqh(zzb);
                }
                return new emh();
            }
            return new lsh(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        return (byte) 1;
    }
}
