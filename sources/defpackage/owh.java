package defpackage;
public final class owh extends ofh {
    private static final owh zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        owh owhVar = new owh();
        zzb = owhVar;
        ofh.k(owh.class, owhVar);
    }

    public static void n(owh owhVar, String str) {
        owhVar.zzd |= 8;
        owhVar.zzh = str;
    }

    public static void o(owh owhVar, String str) {
        str.getClass();
        owhVar.zzd |= 2;
        owhVar.zzf = str;
    }

    public static void p(owh owhVar, int i) {
        owhVar.zzd |= 16;
        owhVar.zzi = i;
    }

    public static void q(owh owhVar, int i) {
        owhVar.zzg = emg.c(i);
        owhVar.zzd |= 4;
    }

    public static void r(owh owhVar, int i) {
        owhVar.zzd |= 1;
        owhVar.zze = i;
    }

    public static vvh s() {
        return (vvh) zzb.f();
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
                    return new qdh(zzb);
                }
                return new owh();
            }
            return new eoh(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", k4h.d, "zzh", "zzi"});
        }
        return (byte) 1;
    }
}
