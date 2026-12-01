package defpackage;
public final class uef extends zof {
    private static final uef zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        ?? zofVar = new zof();
        zzb = zofVar;
        zof.e(uef.class, zofVar);
    }

    public static sef l() {
        return (sef) zzb.j();
    }

    public static void m(uef uefVar, int i) {
        uefVar.zzd |= 2;
        uefVar.zzf = i;
    }

    public static void n(uef uefVar, int i) {
        uefVar.zzd |= 4;
        uefVar.zzg = i;
    }

    public static void o(uef uefVar, int i) {
        uefVar.zzd |= 8;
        uefVar.zzh = i;
    }

    public static void p(uef uefVar, int i) {
        uefVar.zze = i - 1;
        uefVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, zof zofVar) {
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
                    return new yof(zzb);
                }
                return new zof();
            }
            return new wqf(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", pi5.x, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
