package defpackage;
public final class ndf extends aof {
    private static final ndf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? aofVar = new aof();
        zzb = aofVar;
        aof.e(ndf.class, aofVar);
    }

    public static ldf l() {
        return (ldf) zzb.j();
    }

    public static void m(ndf ndfVar, int i) {
        ndfVar.zzd |= 2;
        ndfVar.zzf = i;
    }

    public static void n(ndf ndfVar, int i) {
        ndfVar.zzd |= 4;
        ndfVar.zzg = i;
    }

    public static void o(ndf ndfVar, boolean z) {
        ndfVar.zzd |= 8;
        ndfVar.zzh = z;
    }

    public static void p(ndf ndfVar, int i) {
        ndfVar.zze = i - 1;
        ndfVar.zzd |= 1;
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
            return new xpf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", ak2.x, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
