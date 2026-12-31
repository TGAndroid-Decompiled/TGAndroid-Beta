package defpackage;
public final class uyh extends ofh {
    private static final uyh zzb;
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
        uyh uyhVar = new uyh();
        zzb = uyhVar;
        ofh.k(uyh.class, uyhVar);
    }

    public static void n(uyh uyhVar, int i) {
        uyhVar.zzd |= 128;
        uyhVar.zzl = i;
    }

    public static void o(uyh uyhVar, int i) {
        uyhVar.zzd |= 256;
        uyhVar.zzm = i;
    }

    public static void p(uyh uyhVar, int i) {
        uyhVar.zzd |= 8;
        uyhVar.zzh = i;
    }

    public static void q(uyh uyhVar, long j) {
        uyhVar.zzd |= 16;
        uyhVar.zzi = j;
    }

    public static void r(uyh uyhVar, long j) {
        uyhVar.zzd |= 32;
        uyhVar.zzj = j;
    }

    public static void s(uyh uyhVar) {
        uyhVar.zzd |= 512;
        uyhVar.zzn = 772604006L;
    }

    public static void t(uyh uyhVar, String str) {
        str.getClass();
        uyhVar.zzd |= 4;
        uyhVar.zzg = str;
    }

    public static void u(uyh uyhVar) {
        uyhVar.zzd |= 64;
        uyhVar.zzk = false;
    }

    public static void v(uyh uyhVar) {
        uyhVar.zzd |= 1;
        uyhVar.zze = "8.0.0";
    }

    public static void w(uyh uyhVar, String str) {
        uyhVar.zzd |= 2;
        uyhVar.zzf = str;
    }

    public static jyh x() {
        return (jyh) zzb.f();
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
                return new uyh();
            }
            return new eoh(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        return (byte) 1;
    }
}
