package defpackage;
public final class ahf extends isf {
    private static final ahf zzb;
    private int zzd;
    private vjf zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private hnf zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        ?? isfVar = new isf();
        zzb = isfVar;
        isf.e(ahf.class, isfVar);
    }

    public static zgf l() {
        return (zgf) zzb.j();
    }

    public static zgf m(ahf ahfVar) {
        hsf j = zzb.j();
        isf isfVar = j.a;
        if (!isfVar.equals(ahfVar)) {
            if (!j.b.g()) {
                isf isfVar2 = (isf) isfVar.h(4, null);
                duf.c.a(isfVar2.getClass()).c(isfVar2, j.b);
                j.b = isfVar2;
            }
            isf isfVar3 = j.b;
            duf.c.a(isfVar3.getClass()).c(isfVar3, ahfVar);
        }
        return (zgf) j;
    }

    public static ahf n() {
        return zzb;
    }

    public static void o(ahf ahfVar, vjf vjfVar) {
        ahfVar.zze = vjfVar;
        ahfVar.zzd |= 1;
    }

    public static void p(ahf ahfVar, boolean z) {
        ahfVar.zzd |= 2;
        ahfVar.zzf = z;
    }

    public static void q(ahf ahfVar, long j) {
        ahfVar.zzd |= 4;
        ahfVar.zzg = j;
    }

    public static void r(ahf ahfVar, int i) {
        ahfVar.zzd |= 64;
        ahfVar.zzk = i;
    }

    public static void s(ahf ahfVar, int i) {
        ahfVar.zzd |= 128;
        ahfVar.zzl = i;
    }

    public static void t(ahf ahfVar, int i) {
        ahfVar.zzd |= 1024;
        ahfVar.zzo = i;
    }

    public static void u(ahf ahfVar, boolean z) {
        ahfVar.zzd |= 2048;
        ahfVar.zzp = z;
    }

    public static void v(ahf ahfVar, int i) {
        ahfVar.zzd |= 4096;
        ahfVar.zzq = i;
    }

    public static void w(ahf ahfVar, int i) {
        ahfVar.zzd |= 8192;
        ahfVar.zzr = i;
    }

    public static void x(ahf ahfVar, boolean z) {
        ahfVar.zzd |= 16384;
        ahfVar.zzs = z;
    }

    @Override
    public final Object h(int i, isf isfVar) {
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
                    return new hsf(zzb);
                }
                return new isf();
            }
            return new fuf(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", wcf.n, "zzj", rje.f, "zzk", "zzl", "zzm", "zzn", hm7.r, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        return (byte) 1;
    }
}
