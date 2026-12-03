package defpackage;
public final class swe extends kde {
    private static final swe zzb;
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
        swe sweVar = new swe();
        zzb = sweVar;
        kde.k(swe.class, sweVar);
    }

    public static void n(swe sweVar, int i) {
        sweVar.zzd |= 128;
        sweVar.zzl = i;
    }

    public static void o(swe sweVar, int i) {
        sweVar.zzd |= 256;
        sweVar.zzm = i;
    }

    public static void p(swe sweVar, int i) {
        sweVar.zzd |= 8;
        sweVar.zzh = i;
    }

    public static void q(swe sweVar, long j) {
        sweVar.zzd |= 16;
        sweVar.zzi = j;
    }

    public static void r(swe sweVar, long j) {
        sweVar.zzd |= 32;
        sweVar.zzj = j;
    }

    public static void s(swe sweVar) {
        sweVar.zzd |= 512;
        sweVar.zzn = 772604006L;
    }

    public static void t(swe sweVar, String str) {
        str.getClass();
        sweVar.zzd |= 4;
        sweVar.zzg = str;
    }

    public static void u(swe sweVar) {
        sweVar.zzd |= 64;
        sweVar.zzk = false;
    }

    public static void v(swe sweVar) {
        sweVar.zzd |= 1;
        sweVar.zze = "8.0.0";
    }

    public static void w(swe sweVar, String str) {
        sweVar.zzd |= 2;
        sweVar.zzf = str;
    }

    public static hwe x() {
        return (hwe) zzb.f();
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
                    return new mbe(zzb);
                }
                return new swe();
            }
            return new cme(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        return (byte) 1;
    }
}
