package defpackage;
public final class dff extends dpf {
    private static final dff zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        ?? dpfVar = new dpf();
        zzb = dpfVar;
        dpf.e(dff.class, dpfVar);
    }

    public static bff l() {
        return (bff) zzb.j();
    }

    public static void m(dff dffVar, int i) {
        dffVar.zzd |= 2;
        dffVar.zzf = i;
    }

    public static void n(dff dffVar, int i) {
        dffVar.zze = i - 1;
        dffVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, dpf dpfVar) {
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
                    return new cpf(zzb);
                }
                return new dpf();
            }
            return new arf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", xff.y, "zzf"});
        }
        return (byte) 1;
    }
}
