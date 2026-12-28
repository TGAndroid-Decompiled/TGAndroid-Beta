package defpackage;
public final class glh extends g4h {
    private static final glh zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        glh glhVar = new glh();
        zzb = glhVar;
        g4h.k(glh.class, glhVar);
    }

    public static void n(glh glhVar, String str) {
        glhVar.zzd |= 8;
        glhVar.zzh = str;
    }

    public static void o(glh glhVar, String str) {
        str.getClass();
        glhVar.zzd |= 2;
        glhVar.zzf = str;
    }

    public static void p(glh glhVar, int i) {
        glhVar.zzd |= 16;
        glhVar.zzi = i;
    }

    public static void q(glh glhVar, int i) {
        glhVar.zzg = fhg.c(i);
        glhVar.zzd |= 4;
    }

    public static void r(glh glhVar, int i) {
        glhVar.zzd |= 1;
        glhVar.zze = i;
    }

    public static nkh s() {
        return (nkh) zzb.f();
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
                return new glh();
            }
            return new wch(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", btg.d, "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
