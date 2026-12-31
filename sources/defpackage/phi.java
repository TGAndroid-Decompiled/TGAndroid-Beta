package defpackage;
public final class phi extends asi {
    private static final phi zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? asiVar = new asi();
        zzb = asiVar;
        asi.e(phi.class, asiVar);
    }

    public static nhi l() {
        return (nhi) zzb.j();
    }

    public static void m(phi phiVar, int i) {
        phiVar.zzd |= 2;
        phiVar.zzf = i;
    }

    public static void n(phi phiVar, int i) {
        phiVar.zzd |= 4;
        phiVar.zzg = i;
    }

    public static void o(phi phiVar, boolean z) {
        phiVar.zzd |= 8;
        phiVar.zzh = z;
    }

    public static void p(phi phiVar, int i) {
        phiVar.zze = i - 1;
        phiVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, asi asiVar) {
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
                    return new zri(zzb);
                }
                return new asi();
            }
            return new xti(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", fk7.x, "zzf", "zzg", "zzh"});
        }
        return (byte) 1;
    }
}
