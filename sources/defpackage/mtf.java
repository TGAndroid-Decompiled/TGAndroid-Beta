package defpackage;
public final class mtf extends v4g {
    private static final mtf zzb;
    private int zzd;
    private hwf zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private uzf zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        ?? v4gVar = new v4g();
        zzb = v4gVar;
        v4g.e(mtf.class, v4gVar);
    }

    public static ltf l() {
        return (ltf) zzb.j();
    }

    public static ltf m(mtf mtfVar) {
        u4g j = zzb.j();
        v4g v4gVar = j.a;
        if (!v4gVar.equals(mtfVar)) {
            if (!j.b.g()) {
                v4g v4gVar2 = (v4g) v4gVar.h(4, null);
                q6g.c.a(v4gVar2.getClass()).c(v4gVar2, j.b);
                j.b = v4gVar2;
            }
            v4g v4gVar3 = j.b;
            q6g.c.a(v4gVar3.getClass()).c(v4gVar3, mtfVar);
        }
        return (ltf) j;
    }

    public static mtf n() {
        return zzb;
    }

    public static void o(mtf mtfVar, hwf hwfVar) {
        mtfVar.zze = hwfVar;
        mtfVar.zzd |= 1;
    }

    public static void p(mtf mtfVar, boolean z) {
        mtfVar.zzd |= 2;
        mtfVar.zzf = z;
    }

    public static void q(mtf mtfVar, long j) {
        mtfVar.zzd |= 4;
        mtfVar.zzg = j;
    }

    public static void r(mtf mtfVar, int i) {
        mtfVar.zzd |= 64;
        mtfVar.zzk = i;
    }

    public static void s(mtf mtfVar, int i) {
        mtfVar.zzd |= 128;
        mtfVar.zzl = i;
    }

    public static void t(mtf mtfVar, int i) {
        mtfVar.zzd |= 1024;
        mtfVar.zzo = i;
    }

    public static void u(mtf mtfVar, boolean z) {
        mtfVar.zzd |= 2048;
        mtfVar.zzp = z;
    }

    public static void v(mtf mtfVar, int i) {
        mtfVar.zzd |= 4096;
        mtfVar.zzq = i;
    }

    public static void w(mtf mtfVar, int i) {
        mtfVar.zzd |= 8192;
        mtfVar.zzr = i;
    }

    public static void x(mtf mtfVar, boolean z) {
        mtfVar.zzd |= 16384;
        mtfVar.zzs = z;
    }

    @Override
    public final Object h(int i, v4g v4gVar) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return null;
                        }
                        return zzb;
                    }
                    return new u4g(zzb);
                }
                return new v4g();
            }
            return new s6g(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", pvf.n, "zzj", jsf.n, "zzk", "zzl", "zzm", "zzn", ipf.s, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        return (byte) 1;
    }
}
