package defpackage;
public final class jdf extends aof {
    private static final jdf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        ?? aofVar = new aof();
        zzb = aofVar;
        aof.e(jdf.class, aofVar);
    }

    public static hdf l() {
        return (hdf) zzb.j();
    }

    public static void m(jdf jdfVar, int i) {
        jdfVar.zzd |= 2;
        jdfVar.zzf = i;
    }

    public static void n(jdf jdfVar, int i) {
        jdfVar.zzd |= 4;
        jdfVar.zzg = i;
    }

    public static void o(jdf jdfVar, int i) {
        jdfVar.zzd |= 8;
        jdfVar.zzh = i;
    }

    public static void p(jdf jdfVar, int i) {
        jdfVar.zzd |= 16;
        jdfVar.zzi = i;
    }

    public static void q(jdf jdfVar, int i) {
        jdfVar.zze = i - 1;
        jdfVar.zzd |= 1;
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
            return new xpf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", hof.y, "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
