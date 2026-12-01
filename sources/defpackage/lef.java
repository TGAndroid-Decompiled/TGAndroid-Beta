package defpackage;
public final class lef extends cpf {
    private static final lef zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        ?? cpfVar = new cpf();
        zzb = cpfVar;
        cpf.e(lef.class, cpfVar);
    }

    public static jef l() {
        return (jef) zzb.j();
    }

    public static void m(lef lefVar, int i) {
        lefVar.zzd |= 2;
        lefVar.zzf = i;
    }

    public static void n(lef lefVar, int i) {
        lefVar.zzd |= 4;
        lefVar.zzg = i;
    }

    public static void o(lef lefVar, int i) {
        lefVar.zzd |= 8;
        lefVar.zzh = i;
    }

    public static void p(lef lefVar, int i) {
        lefVar.zzd |= 16;
        lefVar.zzi = i;
    }

    public static void q(lef lefVar, int i) {
        lefVar.zze = i - 1;
        lefVar.zzd |= 1;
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
            return new zqf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", jpf.y, "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
