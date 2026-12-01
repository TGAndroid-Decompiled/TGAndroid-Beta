package defpackage;
public final class cff extends cpf {
    private static final cff zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        ?? cpfVar = new cpf();
        zzb = cpfVar;
        cpf.e(cff.class, cpfVar);
    }

    public static aff l() {
        return (aff) zzb.j();
    }

    public static void m(cff cffVar, int i) {
        cffVar.zzd |= 2;
        cffVar.zzf = i;
    }

    public static void n(cff cffVar, int i) {
        cffVar.zze = i - 1;
        cffVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, cpf cpfVar) {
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
                    return new bpf(zzb);
                }
                return new cpf();
            }
            return new zqf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", wff.y, "zzf"});
        }
        return (byte) 1;
    }
}
