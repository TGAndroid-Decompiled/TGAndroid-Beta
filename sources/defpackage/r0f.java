package defpackage;
public final class r0f extends jhe {
    private static final r0f zzb;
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
        r0f r0fVar = new r0f();
        zzb = r0fVar;
        jhe.k(r0f.class, r0fVar);
    }

    public static void n(r0f r0fVar, int i) {
        r0fVar.zzd |= 128;
        r0fVar.zzl = i;
    }

    public static void o(r0f r0fVar, int i) {
        r0fVar.zzd |= 256;
        r0fVar.zzm = i;
    }

    public static void p(r0f r0fVar, int i) {
        r0fVar.zzd |= 8;
        r0fVar.zzh = i;
    }

    public static void q(r0f r0fVar, long j) {
        r0fVar.zzd |= 16;
        r0fVar.zzi = j;
    }

    public static void r(r0f r0fVar, long j) {
        r0fVar.zzd |= 32;
        r0fVar.zzj = j;
    }

    public static void s(r0f r0fVar) {
        r0fVar.zzd |= 512;
        r0fVar.zzn = 772604006L;
    }

    public static void t(r0f r0fVar, String str) {
        str.getClass();
        r0fVar.zzd |= 4;
        r0fVar.zzg = str;
    }

    public static void u(r0f r0fVar) {
        r0fVar.zzd |= 64;
        r0fVar.zzk = false;
    }

    public static void v(r0f r0fVar) {
        r0fVar.zzd |= 1;
        r0fVar.zze = "8.0.0";
    }

    public static void w(r0f r0fVar, String str) {
        r0fVar.zzd |= 2;
        r0fVar.zzf = str;
    }

    public static g0f x() {
        return (g0f) zzb.f();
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
                    return new lfe(zzb);
                }
                return new r0f();
            }
            return new bqe(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        return (byte) 1;
    }
}
