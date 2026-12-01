package defpackage;
public final class uve extends lce {
    private static final uve zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private int zzh;
    private long zzi;
    private long zzj;
    private boolean zzk;
    private int zzl;
    private int zzm;
    private long zzn;

    static {
        uve uveVar = new uve();
        zzb = uveVar;
        lce.k(uve.class, uveVar);
    }

    public static void n(uve uveVar, int i) {
        uveVar.zzd |= 128;
        uveVar.zzl = i;
    }

    public static void o(uve uveVar, int i) {
        uveVar.zzd |= 256;
        uveVar.zzm = i;
    }

    public static void p(uve uveVar, int i) {
        uveVar.zzd |= 8;
        uveVar.zzh = i;
    }

    public static void q(uve uveVar, long j) {
        uveVar.zzd |= 16;
        uveVar.zzi = j;
    }

    public static void r(uve uveVar, long j) {
        uveVar.zzd |= 32;
        uveVar.zzj = j;
    }

    public static void s(uve uveVar) {
        uveVar.zzd |= 512;
        uveVar.zzn = 772604006L;
    }

    public static void t(uve uveVar, String str) {
        str.getClass();
        uveVar.zzd |= 4;
        uveVar.zzg = str;
    }

    public static void u(uve uveVar) {
        uveVar.zzd |= 64;
        uveVar.zzk = false;
    }

    public static void v(uve uveVar) {
        uveVar.zzd |= 1;
        uveVar.zze = "8.0.0";
    }

    public static void w(uve uveVar, String str) {
        uveVar.zzd |= 2;
        uveVar.zzf = str;
    }

    public static jve x() {
        return (jve) zzb.f();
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
                    return new nae(zzb);
                }
                return new uve();
            }
            return new dle(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        return (byte) 1;
    }
}
