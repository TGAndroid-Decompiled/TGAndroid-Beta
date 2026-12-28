package defpackage;
public final class ash extends g4h {
    private static final ash zzb;
    private int zzd;
    private glh zze;
    private long zzf;

    static {
        ?? g4hVar = new g4h();
        zzb = g4hVar;
        g4h.k(ash.class, g4hVar);
    }

    public static void n(ash ashVar, glh glhVar) {
        ashVar.zze = glhVar;
        ashVar.zzd |= 1;
    }

    public static void o(ash ashVar, long j) {
        ashVar.zzd |= 2;
        ashVar.zzf = j;
    }

    public static prh p() {
        return (prh) zzb.f();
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
                return new g4h();
            }
            return new wch(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
