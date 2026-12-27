package defpackage;
public final class bgh extends oqh {
    private static final bgh zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? oqhVar = new oqh();
        zzb = oqhVar;
        oqh.e(bgh.class, oqhVar);
    }

    public static zfh l() {
        return (zfh) zzb.j();
    }

    public static void m(bgh bghVar, int i) {
        bghVar.zzd |= 2;
        bghVar.zzf = i;
    }

    public static void n(bgh bghVar, int i) {
        bghVar.zzd |= 4;
        bghVar.zzg = i;
    }

    public static void o(bgh bghVar, boolean z) {
        bghVar.zzd |= 8;
        bghVar.zzh = z;
    }

    public static void p(bgh bghVar, int i) {
        bghVar.zze = i - 1;
        bghVar.zzd |= 1;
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
            return new lsh(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", ju7.w, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
