package defpackage;
public final class jye extends afe {
    private static final jye zzb;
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
        jye jyeVar = new jye();
        zzb = jyeVar;
        afe.k(jye.class, jyeVar);
    }

    public static void n(jye jyeVar, int i) {
        jyeVar.zzd |= 128;
        jyeVar.zzl = i;
    }

    public static void o(jye jyeVar, int i) {
        jyeVar.zzd |= 256;
        jyeVar.zzm = i;
    }

    public static void p(jye jyeVar, int i) {
        jyeVar.zzd |= 8;
        jyeVar.zzh = i;
    }

    public static void q(jye jyeVar, long j) {
        jyeVar.zzd |= 16;
        jyeVar.zzi = j;
    }

    public static void r(jye jyeVar, long j) {
        jyeVar.zzd |= 32;
        jyeVar.zzj = j;
    }

    public static void s(jye jyeVar) {
        jyeVar.zzd |= 512;
        jyeVar.zzn = 772604006L;
    }

    public static void t(jye jyeVar, String str) {
        str.getClass();
        jyeVar.zzd |= 4;
        jyeVar.zzg = str;
    }

    public static void u(jye jyeVar) {
        jyeVar.zzd |= 64;
        jyeVar.zzk = false;
    }

    public static void v(jye jyeVar) {
        jyeVar.zzd |= 1;
        jyeVar.zze = "8.0.0";
    }

    public static void w(jye jyeVar, String str) {
        jyeVar.zzd |= 2;
        jyeVar.zzf = str;
    }

    public static yxe x() {
        return (yxe) zzb.f();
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
                    return new cde(zzb);
                }
                return new jye();
            }
            return new rne(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        return (byte) 1;
    }
}
