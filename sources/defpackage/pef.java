package defpackage;
public final class pef extends cpf {
    private static final pef zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? cpfVar = new cpf();
        zzb = cpfVar;
        cpf.e(pef.class, cpfVar);
    }

    public static nef l() {
        return (nef) zzb.j();
    }

    public static void m(pef pefVar, int i) {
        pefVar.zzd |= 2;
        pefVar.zzf = i;
    }

    public static void n(pef pefVar, int i) {
        pefVar.zzd |= 4;
        pefVar.zzg = i;
    }

    public static void o(pef pefVar, boolean z) {
        pefVar.zzd |= 8;
        pefVar.zzh = z;
    }

    public static void p(pef pefVar, int i) {
        pefVar.zze = i - 1;
        pefVar.zzd |= 1;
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
            return new zqf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", tk2.x, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
