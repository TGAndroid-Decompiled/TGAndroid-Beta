package defpackage;
public final class mnh extends g4h {
    private static final mnh zzb;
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
        mnh mnhVar = new mnh();
        zzb = mnhVar;
        g4h.k(mnh.class, mnhVar);
    }

    public static void n(mnh mnhVar, int i) {
        mnhVar.zzd |= 128;
        mnhVar.zzl = i;
    }

    public static void o(mnh mnhVar, int i) {
        mnhVar.zzd |= 256;
        mnhVar.zzm = i;
    }

    public static void p(mnh mnhVar, int i) {
        mnhVar.zzd |= 8;
        mnhVar.zzh = i;
    }

    public static void q(mnh mnhVar, long j) {
        mnhVar.zzd |= 16;
        mnhVar.zzi = j;
    }

    public static void r(mnh mnhVar, long j) {
        mnhVar.zzd |= 32;
        mnhVar.zzj = j;
    }

    public static void s(mnh mnhVar) {
        mnhVar.zzd |= 512;
        mnhVar.zzn = 772604006L;
    }

    public static void t(mnh mnhVar, String str) {
        str.getClass();
        mnhVar.zzd |= 4;
        mnhVar.zzg = str;
    }

    public static void u(mnh mnhVar) {
        mnhVar.zzd |= 64;
        mnhVar.zzk = false;
    }

    public static void v(mnh mnhVar) {
        mnhVar.zzd |= 1;
        mnhVar.zze = "8.0.0";
    }

    public static void w(mnh mnhVar, String str) {
        mnhVar.zzd |= 2;
        mnhVar.zzf = str;
    }

    public static bnh x() {
        return (bnh) zzb.f();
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
                    return new i2h(zzb);
                }
                return new mnh();
            }
            return new wch(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        return (byte) 1;
    }
}
