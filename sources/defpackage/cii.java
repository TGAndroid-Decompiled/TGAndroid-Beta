package defpackage;
public final class cii extends asi {
    private static final cii zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        ?? asiVar = new asi();
        zzb = asiVar;
        asi.e(cii.class, asiVar);
    }

    public static aii l() {
        return (aii) zzb.j();
    }

    public static void m(cii ciiVar, int i) {
        ciiVar.zzd |= 2;
        ciiVar.zzf = i;
    }

    public static void n(cii ciiVar, int i) {
        ciiVar.zze = i - 1;
        ciiVar.zzd |= 1;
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
            return new xti(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zzd", "zze", hsi.y, "zzf"});
        }
        return (byte) 1;
    }
}
