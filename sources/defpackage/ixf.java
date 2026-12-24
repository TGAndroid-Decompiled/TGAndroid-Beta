package defpackage;
public final class ixf extends h7g {
    private static final ixf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        ?? h7gVar = new h7g();
        zzb = h7gVar;
        h7g.e(ixf.class, h7gVar);
    }

    public static gxf l() {
        return (gxf) zzb.j();
    }

    public static void m(ixf ixfVar, int i) {
        ixfVar.zzd |= 2;
        ixfVar.zzf = i;
    }

    public static void n(ixf ixfVar, int i) {
        ixfVar.zze = i - 1;
        ixfVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, h7g h7gVar) {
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
                    return new g7g(zzb);
                }
                return new h7g();
            }
            return new e9g(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", o7g.y, "zzf"});
        }
        return (byte) 1;
    }
}
