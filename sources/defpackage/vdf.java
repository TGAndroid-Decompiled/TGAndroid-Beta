package defpackage;
public final class vdf extends aof {
    private static final vdf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        ?? aofVar = new aof();
        zzb = aofVar;
        aof.e(vdf.class, aofVar);
    }

    public static tdf l() {
        return (tdf) zzb.j();
    }

    public static void m(vdf vdfVar, int i) {
        vdfVar.zzd |= 2;
        vdfVar.zzf = i;
    }

    public static void n(vdf vdfVar, int i) {
        vdfVar.zzd |= 4;
        vdfVar.zzg = i;
    }

    public static void o(vdf vdfVar, int i) {
        vdfVar.zzd |= 8;
        vdfVar.zzh = i;
    }

    public static void p(vdf vdfVar, int i) {
        vdfVar.zze = i - 1;
        vdfVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, aof aofVar) {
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
                    return new znf(zzb);
                }
                return new aof();
            }
            return new xpf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", sh5.x, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
