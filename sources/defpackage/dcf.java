package defpackage;
public final class dcf extends umf {
    private static final dcf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        ?? umfVar = new umf();
        zzb = umfVar;
        umf.e(dcf.class, umfVar);
    }

    public static bcf l() {
        return (bcf) zzb.j();
    }

    public static void m(dcf dcfVar, int i) {
        dcfVar.zzd |= 2;
        dcfVar.zzf = i;
    }

    public static void n(dcf dcfVar, int i) {
        dcfVar.zzd |= 4;
        dcfVar.zzg = i;
    }

    public static void o(dcf dcfVar, int i) {
        dcfVar.zzd |= 8;
        dcfVar.zzh = i;
    }

    public static void p(dcf dcfVar, int i) {
        dcfVar.zzd |= 16;
        dcfVar.zzi = i;
    }

    public static void q(dcf dcfVar, int i) {
        dcfVar.zze = i - 1;
        dcfVar.zzd |= 1;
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
            return new rof(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", bnf.y, "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
