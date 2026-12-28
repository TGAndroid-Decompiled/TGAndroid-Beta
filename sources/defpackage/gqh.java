package defpackage;
public final class gqh extends g4h {
    private static final gqh zzb;
    private int zzd;
    private e5h zze = qch.e;
    private String zzf = "";
    private boolean zzg;

    static {
        gqh gqhVar = new gqh();
        zzb = gqhVar;
        g4h.k(gqh.class, gqhVar);
    }

    public static void n(gqh gqhVar, boolean z) {
        gqhVar.zzd |= 2;
        gqhVar.zzg = z;
    }

    public static gqh o() {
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
                    return new i2h(zzb);
                }
                return new gqh();
            }
            return new wch(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", wph.class, "zzf", "zzg"});
        }
        return (byte) 1;
    }
}
