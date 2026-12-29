package defpackage;
public final class grh extends a8h {
    private static final grh zzb;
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
        grh grhVar = new grh();
        zzb = grhVar;
        a8h.k(grh.class, grhVar);
    }

    public static void n(grh grhVar, int i) {
        grhVar.zzd |= 128;
        grhVar.zzl = i;
    }

    public static void o(grh grhVar, int i) {
        grhVar.zzd |= 256;
        grhVar.zzm = i;
    }

    public static void p(grh grhVar, int i) {
        grhVar.zzd |= 8;
        grhVar.zzh = i;
    }

    public static void q(grh grhVar, long j) {
        grhVar.zzd |= 16;
        grhVar.zzi = j;
    }

    public static void r(grh grhVar, long j) {
        grhVar.zzd |= 32;
        grhVar.zzj = j;
    }

    public static void s(grh grhVar) {
        grhVar.zzd |= 512;
        grhVar.zzn = 772604006L;
    }

    public static void t(grh grhVar, String str) {
        str.getClass();
        grhVar.zzd |= 4;
        grhVar.zzg = str;
    }

    public static void u(grh grhVar) {
        grhVar.zzd |= 64;
        grhVar.zzk = false;
    }

    public static void v(grh grhVar) {
        grhVar.zzd |= 1;
        grhVar.zze = "8.0.0";
    }

    public static void w(grh grhVar, String str) {
        grhVar.zzd |= 2;
        grhVar.zzf = str;
    }

    public static vqh x() {
        return (vqh) zzb.f();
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
                    return new c6h(zzb);
                }
                return new grh();
            }
            return new qgh(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        return (byte) 1;
    }
}
