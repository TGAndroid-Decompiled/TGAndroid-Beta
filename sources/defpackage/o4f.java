package defpackage;
public final class o4f extends gle {
    private static final o4f zzb;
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
        o4f o4fVar = new o4f();
        zzb = o4fVar;
        gle.k(o4f.class, o4fVar);
    }

    public static void n(o4f o4fVar, int i) {
        o4fVar.zzd |= 128;
        o4fVar.zzl = i;
    }

    public static void o(o4f o4fVar, int i) {
        o4fVar.zzd |= 256;
        o4fVar.zzm = i;
    }

    public static void p(o4f o4fVar, int i) {
        o4fVar.zzd |= 8;
        o4fVar.zzh = i;
    }

    public static void q(o4f o4fVar, long j) {
        o4fVar.zzd |= 16;
        o4fVar.zzi = j;
    }

    public static void r(o4f o4fVar, long j) {
        o4fVar.zzd |= 32;
        o4fVar.zzj = j;
    }

    public static void s(o4f o4fVar) {
        o4fVar.zzd |= 512;
        o4fVar.zzn = 772604006L;
    }

    public static void t(o4f o4fVar, String str) {
        str.getClass();
        o4fVar.zzd |= 4;
        o4fVar.zzg = str;
    }

    public static void u(o4f o4fVar) {
        o4fVar.zzd |= 64;
        o4fVar.zzk = false;
    }

    public static void v(o4f o4fVar) {
        o4fVar.zzd |= 1;
        o4fVar.zze = "8.0.0";
    }

    public static void w(o4f o4fVar, String str) {
        o4fVar.zzd |= 2;
        o4fVar.zzf = str;
    }

    public static d4f x() {
        return (d4f) zzb.f();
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
                    return new ije(zzb);
                }
                return new o4f();
            }
            return new xte(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        return (byte) 1;
    }
}
