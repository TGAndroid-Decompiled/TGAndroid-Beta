package defpackage;
public final class eth extends g4h {
    private static final eth zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        ?? g4hVar = new g4h();
        zzb = g4hVar;
        g4h.k(eth.class, g4hVar);
    }

    public static void n(eth ethVar, boolean z) {
        ethVar.zzd |= 8;
        ethVar.zzh = z;
    }

    public static void o(eth ethVar) {
        ethVar.zzd |= 16;
        ethVar.zzi = 0;
    }

    public static void p(eth ethVar, long j) {
        ethVar.zzd |= 4;
        ethVar.zzg = j;
    }

    public static void q(eth ethVar) {
        ethVar.zzd |= 2;
        ethVar.zzf = true;
    }

    public static wsh r() {
        return (wsh) zzb.f();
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
            return new wch(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
