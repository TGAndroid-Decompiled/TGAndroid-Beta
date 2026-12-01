package defpackage;
public final class ief extends zof {
    private static final ief zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        ?? zofVar = new zof();
        zzb = zofVar;
        zof.e(ief.class, zofVar);
    }

    public static gef l() {
        return (gef) zzb.j();
    }

    public static void m(ief iefVar, int i) {
        iefVar.zzd |= 2;
        iefVar.zzf = i;
    }

    public static void n(ief iefVar, int i) {
        iefVar.zzd |= 4;
        iefVar.zzg = i;
    }

    public static void o(ief iefVar, int i) {
        iefVar.zzd |= 8;
        iefVar.zzh = i;
    }

    public static void p(ief iefVar, int i) {
        iefVar.zzd |= 16;
        iefVar.zzi = i;
    }

    public static void q(ief iefVar, int i) {
        iefVar.zze = i - 1;
        iefVar.zzd |= 1;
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
            return new wqf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", gpf.y, "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
