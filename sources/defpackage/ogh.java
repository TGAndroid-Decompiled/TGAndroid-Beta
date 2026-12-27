package defpackage;
public final class ogh extends oqh {
    private static final ogh zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        ?? oqhVar = new oqh();
        zzb = oqhVar;
        oqh.e(ogh.class, oqhVar);
    }

    public static mgh l() {
        return (mgh) zzb.j();
    }

    public static void m(ogh oghVar, int i) {
        oghVar.zzd |= 2;
        oghVar.zzf = i;
    }

    public static void n(ogh oghVar, int i) {
        oghVar.zze = i - 1;
        oghVar.zzd |= 1;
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
            return new lsh(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", vqh.y, "zzf"});
        }
        return (byte) 1;
    }
}
