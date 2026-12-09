package defpackage;
public final class aif extends qsf {
    private static final aif zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        ?? qsfVar = new qsf();
        zzb = qsfVar;
        qsf.e(aif.class, qsfVar);
    }

    public static yhf l() {
        return (yhf) zzb.j();
    }

    public static void m(aif aifVar, int i) {
        aifVar.zzd |= 2;
        aifVar.zzf = i;
    }

    public static void n(aif aifVar, int i) {
        aifVar.zzd |= 4;
        aifVar.zzg = i;
    }

    public static void o(aif aifVar, int i) {
        aifVar.zzd |= 8;
        aifVar.zzh = i;
    }

    public static void p(aif aifVar, int i) {
        aifVar.zzd |= 16;
        aifVar.zzi = i;
    }

    public static void q(aif aifVar, int i) {
        aifVar.zze = i - 1;
        aifVar.zzd |= 1;
    }

    @Override
    public final Object h(int i, qsf qsfVar) {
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
                    return new psf(zzb);
                }
                return new qsf();
            }
            return new nuf(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", xsf.y, "zzf", "zzg", "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
