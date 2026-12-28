package defpackage;
public final class vqh extends g4h {
    private static final vqh zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private mnh zzg;
    private ynh zzh;

    static {
        vqh vqhVar = new vqh();
        zzb = vqhVar;
        g4h.k(vqh.class, vqhVar);
    }

    public static void n(vqh vqhVar, gjh gjhVar) {
        vqhVar.zzf = gjhVar;
        vqhVar.zze = 2;
    }

    public static void o(vqh vqhVar, gkh gkhVar) {
        vqhVar.zzf = gkhVar;
        vqhVar.zze = 3;
    }

    public static void p(vqh vqhVar, wlh wlhVar) {
        wlhVar.getClass();
        vqhVar.zzf = wlhVar;
        vqhVar.zze = 7;
    }

    public static void q(vqh vqhVar, mnh mnhVar) {
        mnhVar.getClass();
        vqhVar.zzg = mnhVar;
        vqhVar.zzd |= 1;
    }

    public static void r(vqh vqhVar, ash ashVar) {
        vqhVar.zzf = ashVar;
        vqhVar.zze = 8;
    }

    public static void s(vqh vqhVar, psh pshVar) {
        vqhVar.zzf = pshVar;
        vqhVar.zze = 4;
    }

    public static mqh t() {
        return (mqh) zzb.f();
    }

    @Override
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            return zzb;
                        }
                        throw null;
                    }
                    return new i2h(zzb);
                }
                return new vqh();
            }
            return new wch(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", gjh.class, gkh.class, psh.class, wmh.class, "zzh", wlh.class, ash.class});
        }
        return (byte) 1;
    }
}
