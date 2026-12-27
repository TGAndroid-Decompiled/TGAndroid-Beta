package defpackage;
public final class fxg extends ydg {
    private static final fxg zzb;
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
        fxg fxgVar = new fxg();
        zzb = fxgVar;
        ydg.k(fxg.class, fxgVar);
    }

    public static void n(fxg fxgVar, int i) {
        fxgVar.zzd |= 128;
        fxgVar.zzl = i;
    }

    public static void o(fxg fxgVar, int i) {
        fxgVar.zzd |= 256;
        fxgVar.zzm = i;
    }

    public static void p(fxg fxgVar, int i) {
        fxgVar.zzd |= 8;
        fxgVar.zzh = i;
    }

    public static void q(fxg fxgVar, long j) {
        fxgVar.zzd |= 16;
        fxgVar.zzi = j;
    }

    public static void r(fxg fxgVar, long j) {
        fxgVar.zzd |= 32;
        fxgVar.zzj = j;
    }

    public static void s(fxg fxgVar) {
        fxgVar.zzd |= 512;
        fxgVar.zzn = 772604006L;
    }

    public static void t(fxg fxgVar, String str) {
        str.getClass();
        fxgVar.zzd |= 4;
        fxgVar.zzg = str;
    }

    public static void u(fxg fxgVar) {
        fxgVar.zzd |= 64;
        fxgVar.zzk = false;
    }

    public static void v(fxg fxgVar) {
        fxgVar.zzd |= 1;
        fxgVar.zze = "8.0.0";
    }

    public static void w(fxg fxgVar, String str) {
        fxgVar.zzd |= 2;
        fxgVar.zzf = str;
    }

    public static uwg x() {
        return (uwg) zzb.f();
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
                    return new acg(zzb);
                }
                return new fxg();
            }
            return new pmg(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        return (byte) 1;
    }
}
