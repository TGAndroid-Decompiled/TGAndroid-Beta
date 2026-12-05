package defpackage;
public final class jgf extends rrf {
    private static final jgf zzb;
    private int zzd;
    private ejf zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private qmf zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        ?? rrfVar = new rrf();
        zzb = rrfVar;
        rrf.e(jgf.class, rrfVar);
    }

    public static igf l() {
        return (igf) zzb.j();
    }

    public static igf m(jgf jgfVar) {
        qrf j = zzb.j();
        rrf rrfVar = j.a;
        if (!rrfVar.equals(jgfVar)) {
            if (!j.b.g()) {
                rrf rrfVar2 = (rrf) rrfVar.h(4, null);
                mtf.c.a(rrfVar2.getClass()).c(rrfVar2, j.b);
                j.b = rrfVar2;
            }
            rrf rrfVar3 = j.b;
            mtf.c.a(rrfVar3.getClass()).c(rrfVar3, jgfVar);
        }
        return (igf) j;
    }

    public static jgf n() {
        return zzb;
    }

    public static void o(jgf jgfVar, ejf ejfVar) {
        jgfVar.zze = ejfVar;
        jgfVar.zzd |= 1;
    }

    public static void p(jgf jgfVar, boolean z) {
        jgfVar.zzd |= 2;
        jgfVar.zzf = z;
    }

    public static void q(jgf jgfVar, long j) {
        jgfVar.zzd |= 4;
        jgfVar.zzg = j;
    }

    public static void r(jgf jgfVar, int i) {
        jgfVar.zzd |= 64;
        jgfVar.zzk = i;
    }

    public static void s(jgf jgfVar, int i) {
        jgfVar.zzd |= 128;
        jgfVar.zzl = i;
    }

    public static void t(jgf jgfVar, int i) {
        jgfVar.zzd |= 1024;
        jgfVar.zzo = i;
    }

    public static void u(jgf jgfVar, boolean z) {
        jgfVar.zzd |= 2048;
        jgfVar.zzp = z;
    }

    public static void v(jgf jgfVar, int i) {
        jgfVar.zzd |= 4096;
        jgfVar.zzq = i;
    }

    public static void w(jgf jgfVar, int i) {
        jgfVar.zzd |= 8192;
        jgfVar.zzr = i;
    }

    public static void x(jgf jgfVar, boolean z) {
        jgfVar.zzd |= 16384;
        jgfVar.zzs = z;
    }

    @Override
    public final Object h(int i, rrf rrfVar) {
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
                    return new qrf(zzb);
                }
                return new rrf();
            }
            return new otf(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", fcf.n, "zzj", aje.f, "zzk", "zzl", "zzm", "zzn", il7.r, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        return (byte) 1;
    }
}
