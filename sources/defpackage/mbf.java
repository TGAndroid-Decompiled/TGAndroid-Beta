package defpackage;
public final class mbf extends dse {
    private static final mbf zzb;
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
        mbf mbfVar = new mbf();
        zzb = mbfVar;
        dse.k(mbf.class, mbfVar);
    }

    public static void n(mbf mbfVar, int i) {
        mbfVar.zzd |= 128;
        mbfVar.zzl = i;
    }

    public static void o(mbf mbfVar, int i) {
        mbfVar.zzd |= 256;
        mbfVar.zzm = i;
    }

    public static void p(mbf mbfVar, int i) {
        mbfVar.zzd |= 8;
        mbfVar.zzh = i;
    }

    public static void q(mbf mbfVar, long j) {
        mbfVar.zzd |= 16;
        mbfVar.zzi = j;
    }

    public static void r(mbf mbfVar, long j) {
        mbfVar.zzd |= 32;
        mbfVar.zzj = j;
    }

    public static void s(mbf mbfVar) {
        mbfVar.zzd |= 512;
        mbfVar.zzn = 772604006L;
    }

    public static void t(mbf mbfVar, String str) {
        str.getClass();
        mbfVar.zzd |= 4;
        mbfVar.zzg = str;
    }

    public static void u(mbf mbfVar) {
        mbfVar.zzd |= 64;
        mbfVar.zzk = false;
    }

    public static void v(mbf mbfVar) {
        mbfVar.zzd |= 1;
        mbfVar.zze = "8.0.0";
    }

    public static void w(mbf mbfVar, String str) {
        mbfVar.zzd |= 2;
        mbfVar.zzf = str;
    }

    public static bbf x() {
        return (bbf) zzb.f();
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
                    return new fqe(zzb);
                }
                return new mbf();
            }
            return new v0f(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        return (byte) 1;
    }
}
