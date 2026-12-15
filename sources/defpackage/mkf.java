package defpackage;
public final class mkf extends nuf {
    private static final mkf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        ?? nufVar = new nuf();
        zzb = nufVar;
        nuf.e(mkf.class, nufVar);
    }

    public static kkf l() {
        return (kkf) zzb.j();
    }

    public static void m(mkf mkfVar, int i) {
        mkfVar.zzd |= 2;
        mkfVar.zzf = i;
    }

    public static void n(mkf mkfVar, int i) {
        mkfVar.zze = i - 1;
        mkfVar.zzd |= 1;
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
            return new kwf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", glf.y, "zzf"});
        }
        return (byte) 1;
    }
}
