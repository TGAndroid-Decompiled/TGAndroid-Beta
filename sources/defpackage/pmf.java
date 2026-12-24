package defpackage;
public final class pmf extends xxf {
    private static final pmf zzb;
    private int zzd;
    private kpf zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private wsf zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        ?? xxfVar = new xxf();
        zzb = xxfVar;
        xxf.e(pmf.class, xxfVar);
    }

    public static omf l() {
        return (omf) zzb.j();
    }

    public static omf m(pmf pmfVar) {
        wxf j = zzb.j();
        xxf xxfVar = j.a;
        if (!xxfVar.equals(pmfVar)) {
            if (!j.b.g()) {
                xxf xxfVar2 = (xxf) xxfVar.h(4, null);
                szf.c.a(xxfVar2.getClass()).c(xxfVar2, j.b);
                j.b = xxfVar2;
            }
            xxf xxfVar3 = j.b;
            szf.c.a(xxfVar3.getClass()).c(xxfVar3, pmfVar);
        }
        return (omf) j;
    }

    public static pmf n() {
        return zzb;
    }

    public static void o(pmf pmfVar, kpf kpfVar) {
        pmfVar.zze = kpfVar;
        pmfVar.zzd |= 1;
    }

    public static void p(pmf pmfVar, boolean z) {
        pmfVar.zzd |= 2;
        pmfVar.zzf = z;
    }

    public static void q(pmf pmfVar, long j) {
        pmfVar.zzd |= 4;
        pmfVar.zzg = j;
    }

    public static void r(pmf pmfVar, int i) {
        pmfVar.zzd |= 64;
        pmfVar.zzk = i;
    }

    public static void s(pmf pmfVar, int i) {
        pmfVar.zzd |= 128;
        pmfVar.zzl = i;
    }

    public static void t(pmf pmfVar, int i) {
        pmfVar.zzd |= 1024;
        pmfVar.zzo = i;
    }

    public static void u(pmf pmfVar, boolean z) {
        pmfVar.zzd |= 2048;
        pmfVar.zzp = z;
    }

    public static void v(pmf pmfVar, int i) {
        pmfVar.zzd |= 4096;
        pmfVar.zzq = i;
    }

    public static void w(pmf pmfVar, int i) {
        pmfVar.zzd |= 8192;
        pmfVar.zzr = i;
    }

    public static void x(pmf pmfVar, boolean z) {
        pmfVar.zzd |= 16384;
        pmfVar.zzs = z;
    }

    @Override
    public final Object h(int i, xxf xxfVar) {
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
                    return new wxf(zzb);
                }
                return new xxf();
            }
            return new uzf(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", lif.n, "zzj", gpe.f, "zzk", "zzl", "zzm", "zzn", mo7.r, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        return (byte) 1;
    }
}
