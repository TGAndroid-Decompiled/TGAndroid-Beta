package defpackage;
public final class pgf extends xrf {
    private static final pgf zzb;
    private int zzd;
    private kjf zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private wmf zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        ?? xrfVar = new xrf();
        zzb = xrfVar;
        xrf.e(pgf.class, xrfVar);
    }

    public static ogf l() {
        return (ogf) zzb.j();
    }

    public static ogf m(pgf pgfVar) {
        wrf j = zzb.j();
        xrf xrfVar = j.a;
        if (!xrfVar.equals(pgfVar)) {
            if (!j.b.g()) {
                xrf xrfVar2 = (xrf) xrfVar.h(4, null);
                stf.c.a(xrfVar2.getClass()).d(xrfVar2, j.b);
                j.b = xrfVar2;
            }
            xrf xrfVar3 = j.b;
            stf.c.a(xrfVar3.getClass()).d(xrfVar3, pgfVar);
        }
        return (ogf) j;
    }

    public static pgf n() {
        return zzb;
    }

    public static void o(pgf pgfVar, kjf kjfVar) {
        pgfVar.zze = kjfVar;
        pgfVar.zzd |= 1;
    }

    public static void p(pgf pgfVar, boolean z) {
        pgfVar.zzd |= 2;
        pgfVar.zzf = z;
    }

    public static void q(pgf pgfVar, long j) {
        pgfVar.zzd |= 4;
        pgfVar.zzg = j;
    }

    public static void r(pgf pgfVar, int i) {
        pgfVar.zzd |= 64;
        pgfVar.zzk = i;
    }

    public static void s(pgf pgfVar, int i) {
        pgfVar.zzd |= 128;
        pgfVar.zzl = i;
    }

    public static void t(pgf pgfVar, int i) {
        pgfVar.zzd |= 1024;
        pgfVar.zzo = i;
    }

    public static void u(pgf pgfVar, boolean z) {
        pgfVar.zzd |= 2048;
        pgfVar.zzp = z;
    }

    public static void v(pgf pgfVar, int i) {
        pgfVar.zzd |= 4096;
        pgfVar.zzq = i;
    }

    public static void w(pgf pgfVar, int i) {
        pgfVar.zzd |= 8192;
        pgfVar.zzr = i;
    }

    public static void x(pgf pgfVar, boolean z) {
        pgfVar.zzd |= 16384;
        pgfVar.zzs = z;
    }

    @Override
    public final Object h(int i, xrf xrfVar) {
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
                    return new wrf(zzb);
                }
                return new xrf();
            }
            return new utf(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", lcf.n, "zzj", fje.f, "zzk", "zzl", "zzm", "zzn", ol7.r, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        return (byte) 1;
    }
}
