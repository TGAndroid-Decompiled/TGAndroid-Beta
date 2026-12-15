package defpackage;
public final class hkf extends nuf {
    private static final hkf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        ?? nufVar = new nuf();
        zzb = nufVar;
        nuf.e(hkf.class, nufVar);
    }

    public static fkf l() {
        return (fkf) zzb.j();
    }

    public static void m(hkf hkfVar, int i) {
        hkfVar.zzd |= 2;
        hkfVar.zzf = i;
    }

    public static void n(hkf hkfVar, int i) {
        hkfVar.zzd |= 4;
        hkfVar.zzg = i;
    }

    public static void o(hkf hkfVar, int i) {
        hkfVar.zzd |= 8;
        hkfVar.zzh = i;
    }

    public static void p(hkf hkfVar, int i) {
        hkfVar.zze = i - 1;
        hkfVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, nuf nufVar) {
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
                    return new muf(zzb);
                }
                return new nuf();
            }
            return new kwf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", am5.x, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
