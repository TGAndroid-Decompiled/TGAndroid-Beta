package defpackage;
public final class jgh extends oqh {
    private static final jgh zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        ?? oqhVar = new oqh();
        zzb = oqhVar;
        oqh.e(jgh.class, oqhVar);
    }

    public static hgh l() {
        return (hgh) zzb.j();
    }

    public static void m(jgh jghVar, int i) {
        jghVar.zzd |= 2;
        jghVar.zzf = i;
    }

    public static void n(jgh jghVar, int i) {
        jghVar.zzd |= 4;
        jghVar.zzg = i;
    }

    public static void o(jgh jghVar, int i) {
        jghVar.zzd |= 8;
        jghVar.zzh = i;
    }

    public static void p(jgh jghVar, int i) {
        jghVar.zze = i - 1;
        jghVar.zzd |= 1;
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
                return new oqh();
            }
            return new lsh(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", yhg.w, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
