package defpackage;
public final class ucf extends umf {
    private static final ucf zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        ?? umfVar = new umf();
        zzb = umfVar;
        umf.e(ucf.class, umfVar);
    }

    public static scf l() {
        return (scf) zzb.j();
    }

    public static void m(ucf ucfVar, int i) {
        ucfVar.zzd |= 2;
        ucfVar.zzf = i;
    }

    public static void n(ucf ucfVar, int i) {
        ucfVar.zze = i - 1;
        ucfVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, umf umfVar) {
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
                    return new tmf(zzb);
                }
                return new umf();
            }
            return new rof(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", odf.y, "zzf"});
        }
        return (byte) 1;
    }
}
