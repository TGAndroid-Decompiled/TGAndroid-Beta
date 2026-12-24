package defpackage;
public final class jnf extends xxf {
    private static final jnf zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? xxfVar = new xxf();
        zzb = xxfVar;
        xxf.e(jnf.class, xxfVar);
    }

    public static hnf l() {
        return (hnf) zzb.j();
    }

    public static void m(jnf jnfVar, int i) {
        jnfVar.zzd |= 2;
        jnfVar.zzf = i;
    }

    public static void n(jnf jnfVar, int i) {
        jnfVar.zzd |= 4;
        jnfVar.zzg = i;
    }

    public static void o(jnf jnfVar, boolean z) {
        jnfVar.zzd |= 8;
        jnfVar.zzh = z;
    }

    public static void p(jnf jnfVar, int i) {
        jnfVar.zze = i - 1;
        jnfVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, xxf xxfVar) {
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
                    return new wxf(zzb);
                }
                return new xxf();
            }
            return new uzf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", bm2.x, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
