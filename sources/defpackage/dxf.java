package defpackage;
public final class dxf extends h7g {
    private static final dxf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        ?? h7gVar = new h7g();
        zzb = h7gVar;
        h7g.e(dxf.class, h7gVar);
    }

    public static bxf l() {
        return (bxf) zzb.j();
    }

    public static void m(dxf dxfVar, int i) {
        dxfVar.zzd |= 2;
        dxfVar.zzf = i;
    }

    public static void n(dxf dxfVar, int i) {
        dxfVar.zzd |= 4;
        dxfVar.zzg = i;
    }

    public static void o(dxf dxfVar, int i) {
        dxfVar.zzd |= 8;
        dxfVar.zzh = i;
    }

    public static void p(dxf dxfVar, int i) {
        dxfVar.zze = i - 1;
        dxfVar.zzd |= 1;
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
            return new e9g(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", sye.w, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
