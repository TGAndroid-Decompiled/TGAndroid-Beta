package defpackage;
public final class n4f extends gle {
    private static final n4f zzb;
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
        n4f n4fVar = new n4f();
        zzb = n4fVar;
        gle.k(n4f.class, n4fVar);
    }

    public static void n(n4f n4fVar, int i) {
        n4fVar.zzd |= 128;
        n4fVar.zzl = i;
    }

    public static void o(n4f n4fVar, int i) {
        n4fVar.zzd |= 256;
        n4fVar.zzm = i;
    }

    public static void p(n4f n4fVar, int i) {
        n4fVar.zzd |= 8;
        n4fVar.zzh = i;
    }

    public static void q(n4f n4fVar, long j) {
        n4fVar.zzd |= 16;
        n4fVar.zzi = j;
    }

    public static void r(n4f n4fVar, long j) {
        n4fVar.zzd |= 32;
        n4fVar.zzj = j;
    }

    public static void s(n4f n4fVar) {
        n4fVar.zzd |= 512;
        n4fVar.zzn = 772604006L;
    }

    public static void t(n4f n4fVar, String str) {
        str.getClass();
        n4fVar.zzd |= 4;
        n4fVar.zzg = str;
    }

    public static void u(n4f n4fVar) {
        n4fVar.zzd |= 64;
        n4fVar.zzk = false;
    }

    public static void v(n4f n4fVar) {
        n4fVar.zzd |= 1;
        n4fVar.zze = "8.0.0";
    }

    public static void w(n4f n4fVar, String str) {
        n4fVar.zzd |= 2;
        n4fVar.zzf = str;
    }

    public static c4f x() {
        return (c4f) zzb.f();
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
                return new n4f();
            }
            return new xte(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        return (byte) 1;
    }
}
