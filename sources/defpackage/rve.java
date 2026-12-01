package defpackage;
public final class rve extends ice {
    private static final rve zzb;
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
        rve rveVar = new rve();
        zzb = rveVar;
        ice.k(rve.class, rveVar);
    }

    public static void n(rve rveVar, int i) {
        rveVar.zzd |= 128;
        rveVar.zzl = i;
    }

    public static void o(rve rveVar, int i) {
        rveVar.zzd |= 256;
        rveVar.zzm = i;
    }

    public static void p(rve rveVar, int i) {
        rveVar.zzd |= 8;
        rveVar.zzh = i;
    }

    public static void q(rve rveVar, long j) {
        rveVar.zzd |= 16;
        rveVar.zzi = j;
    }

    public static void r(rve rveVar, long j) {
        rveVar.zzd |= 32;
        rveVar.zzj = j;
    }

    public static void s(rve rveVar) {
        rveVar.zzd |= 512;
        rveVar.zzn = 772604006L;
    }

    public static void t(rve rveVar, String str) {
        str.getClass();
        rveVar.zzd |= 4;
        rveVar.zzg = str;
    }

    public static void u(rve rveVar) {
        rveVar.zzd |= 64;
        rveVar.zzk = false;
    }

    public static void v(rve rveVar) {
        rveVar.zzd |= 1;
        rveVar.zze = "8.0.0";
    }

    public static void w(rve rveVar, String str) {
        rveVar.zzd |= 2;
        rveVar.zzf = str;
    }

    public static gve x() {
        return (gve) zzb.f();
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
                    return new kae(zzb);
                }
                return new rve();
            }
            return new ale(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        return (byte) 1;
    }
}
