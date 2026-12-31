package defpackage;
public final class lhi extends asi {
    private static final lhi zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        ?? asiVar = new asi();
        zzb = asiVar;
        asi.e(lhi.class, asiVar);
    }

    public static jhi l() {
        return (jhi) zzb.j();
    }

    public static void m(lhi lhiVar, int i) {
        lhiVar.zzd |= 2;
        lhiVar.zzf = i;
    }

    public static void n(lhi lhiVar, int i) {
        lhiVar.zzd |= 4;
        lhiVar.zzg = i;
    }

    public static void o(lhi lhiVar, int i) {
        lhiVar.zzd |= 8;
        lhiVar.zzh = i;
    }

    public static void p(lhi lhiVar, int i) {
        lhiVar.zzd |= 16;
        lhiVar.zzi = i;
    }

    public static void q(lhi lhiVar, int i) {
        lhiVar.zze = i - 1;
        lhiVar.zzd |= 1;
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
            return new xti(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", bj5.x, "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
