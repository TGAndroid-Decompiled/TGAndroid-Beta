package defpackage;
public final class b1f extends the {
    private static final b1f zzb;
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
        b1f b1fVar = new b1f();
        zzb = b1fVar;
        the.k(b1f.class, b1fVar);
    }

    public static void n(b1f b1fVar, int i) {
        b1fVar.zzd |= 128;
        b1fVar.zzl = i;
    }

    public static void o(b1f b1fVar, int i) {
        b1fVar.zzd |= 256;
        b1fVar.zzm = i;
    }

    public static void p(b1f b1fVar, int i) {
        b1fVar.zzd |= 8;
        b1fVar.zzh = i;
    }

    public static void q(b1f b1fVar, long j) {
        b1fVar.zzd |= 16;
        b1fVar.zzi = j;
    }

    public static void r(b1f b1fVar, long j) {
        b1fVar.zzd |= 32;
        b1fVar.zzj = j;
    }

    public static void s(b1f b1fVar) {
        b1fVar.zzd |= 512;
        b1fVar.zzn = 772604006L;
    }

    public static void t(b1f b1fVar, String str) {
        str.getClass();
        b1fVar.zzd |= 4;
        b1fVar.zzg = str;
    }

    public static void u(b1f b1fVar) {
        b1fVar.zzd |= 64;
        b1fVar.zzk = false;
    }

    public static void v(b1f b1fVar) {
        b1fVar.zzd |= 1;
        b1fVar.zze = "8.0.0";
    }

    public static void w(b1f b1fVar, String str) {
        b1fVar.zzd |= 2;
        b1fVar.zzf = str;
    }

    public static q0f x() {
        return (q0f) zzb.f();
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
                    return new vfe(zzb);
                }
                return new b1f();
            }
            return new lqe(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        return (byte) 1;
    }
}
