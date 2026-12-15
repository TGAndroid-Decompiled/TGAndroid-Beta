package defpackage;
public final class kjf extends buf {
    private static final kjf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        ?? bufVar = new buf();
        zzb = bufVar;
        buf.e(kjf.class, bufVar);
    }

    public static ijf l() {
        return (ijf) zzb.j();
    }

    public static void m(kjf kjfVar, int i) {
        kjfVar.zzd |= 2;
        kjfVar.zzf = i;
    }

    public static void n(kjf kjfVar, int i) {
        kjfVar.zzd |= 4;
        kjfVar.zzg = i;
    }

    public static void o(kjf kjfVar, int i) {
        kjfVar.zzd |= 8;
        kjfVar.zzh = i;
    }

    public static void p(kjf kjfVar, int i) {
        kjfVar.zzd |= 16;
        kjfVar.zzi = i;
    }

    public static void q(kjf kjfVar, int i) {
        kjfVar.zze = i - 1;
        kjfVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, buf bufVar) {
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
                    return new auf(zzb);
                }
                return new buf();
            }
            return new yvf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", iuf.y, "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
